package hourglass.backend.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hourglass.backend.aienv.PromptGenerator;
import hourglass.backend.dtos.AiRescheduleResponseDTO;
import hourglass.backend.entities.FixedEvent;
import hourglass.backend.repositories.FixedEventRepository;

import java.util.ArrayList;

@Service
public class FixedEventService {

    private static final Logger log = LoggerFactory.getLogger(FixedEventService.class);

    @Autowired
    private FixedEventRepository fixedEventRepository;

    @Autowired
    private EventService eventService;

    @Autowired
    private PromptGenerator promptGenerator;

    public FixedEvent getById(Long id) {
        return fixedEventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FixedEvent not found with id: " + id));
    }

    public FixedEvent createFixedEvent(FixedEvent fixedEvent) {
        log.info("Create FixedEvent {}", fixedEvent);

        // Validate using EventService
        eventService.validateEvent(fixedEvent);

        return fixedEventRepository.save(fixedEvent);
    }

    public FixedEvent updateFixedEvent(FixedEvent fixedEvent) {
        log.info("Update FixedEvent with ID {}", fixedEvent.getId());

        // Validate the incoming event data
        eventService.validateEvent(fixedEvent);

        // Check if the event exists in the database
        FixedEvent existingEvent = fixedEventRepository.findById(fixedEvent.getId())
            .orElseThrow(() -> new RuntimeException("FixedEvent not found with id: " + fixedEvent.getId()));

        // Update common Event fields using EventService
        eventService.updateEventFields(existingEvent, fixedEvent);

        // Update FixedEvent-specific fields
        existingEvent.setRepeatSchedule(fixedEvent.getRepeatSchedule());

        return fixedEventRepository.save(existingEvent);
    }

    public void deleteFixedEvent(Long id) {
        log.info("Delete FixedEvent with ID {}", id);

        // Check if the event exists before deleting
        FixedEvent existingEvent = fixedEventRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("FixedEvent not found with id: " + id));

        fixedEventRepository.delete(existingEvent);
    }

    public AiRescheduleResponseDTO createFixedEventAiReschedule(FixedEvent fixedEvent) {
        log.info("Create FixedEvent with AI Reschedule {}", fixedEvent);

        // Call existing create method
        FixedEvent savedEvent = createFixedEvent(fixedEvent);

        // Generate prompt for AI rescheduling
        Long userId = savedEvent.getUser().getId();
        String eventPrompt = String.format("A new fixed event '%s' has been created from %s to %s with repeat schedule: %s",
                savedEvent.getName(),
                savedEvent.getStartDateTime(),
                savedEvent.getEndDateTime(),
                savedEvent.getRepeatSchedule());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Send prompt to AI service and return the response
        return sendPromptToAiService(prompt);
    }

    public AiRescheduleResponseDTO updateFixedEventAiReschedule(FixedEvent fixedEvent) {
        log.info("Update FixedEvent with AI Reschedule for ID {}", fixedEvent.getId());

        // Call existing update method
        FixedEvent updatedEvent = updateFixedEvent(fixedEvent);

        // Generate prompt for AI rescheduling
        Long userId = updatedEvent.getUser().getId();
        String eventPrompt = String.format("Fixed event '%s' has been updated - new time: %s to %s with repeat schedule: %s",
                updatedEvent.getName(),
                updatedEvent.getStartDateTime(),
                updatedEvent.getEndDateTime(),
                updatedEvent.getRepeatSchedule());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Send prompt to AI service and return the response
        return sendPromptToAiService(prompt);
    }

    public AiRescheduleResponseDTO deleteFixedEventAiReschedule(Long id) {
        log.info("Delete FixedEvent with AI Reschedule for ID {}", id);

        // Get the fixed event before deletion for generating the prompt
        FixedEvent existingEvent = getById(id);

        // Generate prompt for AI rescheduling before deletion
        Long userId = existingEvent.getUser().getId();
        String eventPrompt = String.format("Fixed event '%s' (originally scheduled from %s to %s with repeat schedule: %s) has been deleted",
                existingEvent.getName(),
                existingEvent.getStartDateTime(),
                existingEvent.getEndDateTime(),
                existingEvent.getRepeatSchedule());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Call existing delete method
        deleteFixedEvent(id);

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
