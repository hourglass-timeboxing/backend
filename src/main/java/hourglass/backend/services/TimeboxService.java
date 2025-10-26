package hourglass.backend.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hourglass.backend.aienv.PromptGenerator;
import hourglass.backend.dtos.AiRescheduleResponseDTO;
import hourglass.backend.entities.Timebox;
import hourglass.backend.repositories.TimeboxRepository;

import java.util.ArrayList;

@Service
public class TimeboxService {

    private static final Logger log = LoggerFactory.getLogger(TimeboxService.class);

    @Autowired
    private TimeboxRepository timeboxRepository;

    @Autowired
    private EventService eventService;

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
        String eventPrompt = String.format("A new timebox '%s' has been created from %s to %s for TodoItem ID %d",
                savedTimebox.getName(),
                savedTimebox.getStartDateTime(),
                savedTimebox.getEndDateTime(),
                savedTimebox.getTodoItem().getId());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Send prompt to AI service and return the response
        return sendPromptToAiService(prompt);
    }

    public AiRescheduleResponseDTO updateTimeboxAiReschedule(Timebox timebox) {
        log.info("Update Timebox with AI Reschedule for ID {}", timebox.getId());

        // Call existing update method
        Timebox updatedTimebox = updateTimebox(timebox);

        // Generate prompt for AI rescheduling
        Long userId = updatedTimebox.getUser().getId();
        String eventPrompt = String.format("Timebox '%s' has been updated - new time: %s to %s for TodoItem ID %d",
                updatedTimebox.getName(),
                updatedTimebox.getStartDateTime(),
                updatedTimebox.getEndDateTime(),
                updatedTimebox.getTodoItem().getId());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Send prompt to AI service and return the response
        return sendPromptToAiService(prompt);
    }

    public AiRescheduleResponseDTO deleteTimeboxAiReschedule(Long id) {
        log.info("Delete Timebox with AI Reschedule for ID {}", id);

        // Get the timebox before deletion for generating the prompt
        Timebox existingTimebox = getById(id);

        // Generate prompt for AI rescheduling before deletion
        Long userId = existingTimebox.getUser().getId();
        String eventPrompt = String.format("Timebox '%s' (originally scheduled from %s to %s for TodoItem ID %d) has been deleted",
                existingTimebox.getName(),
                existingTimebox.getStartDateTime(),
                existingTimebox.getEndDateTime(),
                existingTimebox.getTodoItem().getId());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Call existing delete method
        deleteTimebox(id);

        // Send prompt to AI service and return the response
        return sendPromptToAiService(prompt);
    }

    /**
     * Placeholder method for sending prompts to AI service
     * This should be implemented with actual AI service integration
     *
     * @param prompt The prompt to send to the AI service
     * @return AiRescheduleResponseDTO containing the rescheduled items
     */
    private AiRescheduleResponseDTO sendPromptToAiService(String prompt) {
        log.info("Sending prompt to AI service (placeholder):");
        log.info("Prompt length: {} characters", prompt.length());

        // TODO: Implement actual AI service call here
        // For now, return an empty response
        return new AiRescheduleResponseDTO(
            null, // userId - will be populated by AI service
            new ArrayList<>(), // todoItems
            new ArrayList<>(), // timeboxes
            new ArrayList<>()  // fixedEvents
        );
    }
}
