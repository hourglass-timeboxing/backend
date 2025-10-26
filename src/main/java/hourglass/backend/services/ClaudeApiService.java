package hourglass.backend.services;

import hourglass.backend.aienv.StaticConstraints;
import hourglass.backend.dtos.AiRescheduleResponseDTO;
import hourglass.backend.dtos.ClaudeRequest;
import hourglass.backend.dtos.ClaudeResponse;
import hourglass.backend.dtos.FixedEventDTO;
import hourglass.backend.dtos.TimeboxDTO;
import hourglass.backend.dtos.TodoItemDTO;
import hourglass.backend.entities.FixedEvent;
import hourglass.backend.entities.Timebox;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.repositories.FixedEventRepository;
import hourglass.backend.repositories.TimeboxRepository;
import hourglass.backend.repositories.TodoItemRepository;
import hourglass.backend.utils.Mapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClaudeApiService {

    @Autowired
    private StaticConstraints staticConstraints;

    @Autowired
    private TodoItemRepository todoItemRepository;

    @Autowired
    private FixedEventRepository fixedEventRepository;

    @Autowired
    private TimeboxRepository timeboxRepository;

    @Autowired
    private Mapper mapper;

    @PersistenceContext
    private EntityManager entityManager;

    private final RestTemplate restTemplate;
    private final String apiUrl;
    private final String model;
    private final HttpHeaders headers;

    public ClaudeApiService(
            @Value("${anthropic.api.key}") String apiKey,
            @Value("${anthropic.api.url}") String apiUrl,
            @Value("${anthropic.api.version}") String apiVersion,
            @Value("${anthropic.model}") String model) {
        this.apiUrl = apiUrl;
        this.model = model;
        this.restTemplate = new RestTemplate();

        this.headers = new HttpHeaders();
        this.headers.setContentType(MediaType.APPLICATION_JSON);
        this.headers.set("x-api-key", apiKey);
        this.headers.set("anthropic-version", apiVersion);
    }

    /**
     * Send a prompt to Claude with custom max tokens
     *
     * @param prompt The text prompt to send to Claude
     * @param maxTokens Maximum tokens in the response (default: 1024)
     * @return The response text from Claude
     */
    private String sendPrompt(String prompt, int maxTokens) {
        ClaudeRequest request = new ClaudeRequest(
                model,
                List.of(new ClaudeRequest.Message("user", prompt)),
                maxTokens
        );

        HttpEntity<ClaudeRequest> entity = new HttpEntity<>(request, headers);

        ClaudeResponse response = restTemplate.postForObject(
                apiUrl,
                entity,
                ClaudeResponse.class
        );

        return response != null ? response.getTextContent() : "";
    }

    /**
     * Clean SQL response by removing markdown code fences and extra whitespace
     *
     * @param sqlResponse The raw SQL response from Claude
     * @return Cleaned SQL string ready for execution
     */
    private String cleanSqlResponse(String sqlResponse) {
        if (sqlResponse == null || sqlResponse.trim().isEmpty()) {
            return sqlResponse;
        }

        String cleaned = sqlResponse.trim();

        // Remove markdown code fences (```sql or ``` at start and ``` at end)
        if (cleaned.startsWith("```")) {
            // Remove opening fence (```sql or ```)
            int firstNewline = cleaned.indexOf('\n');
            if (firstNewline != -1) {
                cleaned = cleaned.substring(firstNewline + 1);
            }
        }

        // Remove closing fence (```)
        if (cleaned.endsWith("```")) {
            int lastFence = cleaned.lastIndexOf("```");
            if (lastFence != -1) {
                cleaned = cleaned.substring(0, lastFence);
            }
        }

        return cleaned.trim();
    }

    @Transactional
    public AiRescheduleResponseDTO rescheduleWithClaude(String prompt, int maxTokens, Long userId) {
        String claudeResponse = sendPrompt(prompt, maxTokens);

        // Clean the response by removing markdown code fences
        String cleanedSql = cleanSqlResponse(claudeResponse);

        // Executing SQL query
        entityManager.createNativeQuery(cleanedSql).executeUpdate();

        // Calculate the end of the relevant period
        LocalDateTime periodEndTime = LocalDateTime.now().plusDays(staticConstraints.getRelevantDays());
        // Retrieve all TodoItems for the user
        List<TodoItem> todoItems = todoItemRepository.findByUserId(userId);
        // Retrieve FixedEvents with start date before the period end time
        List<FixedEvent> fixedEvents = fixedEventRepository.findByUserIdAndStartDateTimeBefore(userId, periodEndTime);
        // Retrieve Timeboxes with start date before the period end time
        List<Timebox> timeboxes = timeboxRepository.findByUserIdAndStartDateTimeBefore(userId, periodEndTime);

        // Convert entities to DTOs
        List<TodoItemDTO> todoItemDTOs = todoItems.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
        List<FixedEventDTO> fixedEventDTOs = fixedEvents.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
        List<TimeboxDTO> timeboxDTOs = timeboxes.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());

        return new AiRescheduleResponseDTO(userId, todoItemDTOs, timeboxDTOs, fixedEventDTOs);
    }
}
