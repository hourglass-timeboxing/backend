package hourglass.backend.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hourglass.backend.aienv.PromptGenerator;
import hourglass.backend.dtos.AiRescheduleResponseDTO;
import hourglass.backend.entities.Timebox;
import hourglass.backend.repositories.TimeboxRepository;

@Service
public class TimeboxService {

    private static final Logger log = LoggerFactory.getLogger(TimeboxService.class);

    @Autowired
    private TimeboxRepository timeboxRepository;

    @Autowired
    private EventService eventService;

    @Autowired
    private ClaudeApiService claudeApiService;

    @Autowired
    private PromptGenerator promptGenerator;

    public Timebox getById(Long id) {
        return timeboxRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Timebox not found with id: " + id));
    }

    public Timebox createTimebox(Timebox timebox) {
        log.info("Create Timebox {}", timebox);

        // Validate using EventService
        eventService.validateEvent(timebox);

        return timeboxRepository.save(timebox);
    }

    public Timebox updateTimebox(Timebox timebox) {
        log.info("Update Timebox with ID {}", timebox.getId());

        // Validate the incoming timebox data
        eventService.validateEvent(timebox);

        // Check if the timebox exists in the database
        Timebox existingTimebox = timeboxRepository.findById(timebox.getId())
            .orElseThrow(() -> new RuntimeException("Timebox not found with id: " + timebox.getId()));

        // Update common Event fields using EventService
        eventService.updateEventFields(existingTimebox, timebox);

        // Update Timebox-specific fields
        existingTimebox.setTodoItem(timebox.getTodoItem());

        return timeboxRepository.save(existingTimebox);
    }

    public void deleteTimebox(Long id) {
        log.info("Delete Timebox with ID {}", id);

        // Check if the timebox exists before deleting
        Timebox existingTimebox = timeboxRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Timebox not found with id: " + id));

        timeboxRepository.delete(existingTimebox);
    }

    public AiRescheduleResponseDTO createTimeboxAiReschedule(Timebox timebox) {
        log.info("Create Timebox with AI Reschedule {}", timebox);

        // Call existing create method
        Timebox savedTimebox = createTimebox(timebox);

        // Generate prompt for AI rescheduling
        Long userId = savedTimebox.getUser().getId();
        String eventPrompt = String.format("A new timebox '%s' (with id %d) has been created from %s to %s for TodoItem ID %d",
                savedTimebox.getName(),
                savedTimebox.getId(),
                savedTimebox.getStartDateTime(),
                savedTimebox.getEndDateTime(),
                savedTimebox.getTodoItem().getId());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        return claudeApiService.rescheduleWithClaude(prompt, 4096, userId);
    }

    public AiRescheduleResponseDTO updateTimeboxAiReschedule(Timebox timebox) {
        log.info("Update Timebox with AI Reschedule for ID {}", timebox.getId());

        // Call existing update method
        Timebox updatedTimebox = updateTimebox(timebox);

        // Generate prompt for AI rescheduling
        Long userId = updatedTimebox.getUser().getId();
        String eventPrompt = String.format("Timebox '%s' (with id %d) has been updated - new time: %s to %s for TodoItem ID %d",
                updatedTimebox.getName(),
                updatedTimebox.getId(),
                updatedTimebox.getStartDateTime(),
                updatedTimebox.getEndDateTime(),
                updatedTimebox.getTodoItem().getId());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        return claudeApiService.rescheduleWithClaude(prompt, 4096, userId);
    }

    public AiRescheduleResponseDTO deleteTimeboxAiReschedule(Long id) {
        log.info("Delete Timebox with AI Reschedule for ID {}", id);

        // Get the timebox before deletion for generating the prompt
        Timebox existingTimebox = getById(id);

        // Generate prompt for AI rescheduling before deletion
        Long userId = existingTimebox.getUser().getId();
        String eventPrompt = String.format("Timebox '%s' (with id %d) (originally scheduled from %s to %s for TodoItem ID %d) has been deleted",
                existingTimebox.getName(),
                existingTimebox.getId(),
                existingTimebox.getStartDateTime(),
                existingTimebox.getEndDateTime(),
                existingTimebox.getTodoItem().getId());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Call existing delete method
        deleteTimebox(id);

        return claudeApiService.rescheduleWithClaude(prompt, 4096, userId);
    }
}
