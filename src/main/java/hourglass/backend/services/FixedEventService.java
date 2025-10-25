package hourglass.backend.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hourglass.backend.entities.FixedEvent;
import hourglass.backend.repositories.FixedEventRepository;

@Service
public class FixedEventService {

    private static final Logger log = LoggerFactory.getLogger(FixedEventService.class);

    @Autowired
    private FixedEventRepository fixedEventRepository;

    @Autowired
    private EventService eventService;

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
}
