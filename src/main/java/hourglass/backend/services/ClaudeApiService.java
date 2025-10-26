package hourglass.backend.services;

import hourglass.backend.dtos.AiRescheduleResponseDTO;
import hourglass.backend.dtos.ClaudeRequest;
import hourglass.backend.dtos.ClaudeResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ClaudeApiService {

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

    public AiRescheduleResponseDTO rescheduleWithClaude(String prompt, int maxTokens) {
        String claudeResponse = sendPrompt(prompt, maxTokens);

        // TODO: Execute sql
        // TODO: Query new data from DB and return
        return null;
    }
}
