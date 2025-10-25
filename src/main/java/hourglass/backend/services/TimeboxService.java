package hourglass.backend.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hourglass.backend.entities.Timebox;
import hourglass.backend.repositories.TimeboxRepository;

@Service
public class TimeboxService {

    private static final Logger log = LoggerFactory.getLogger(TimeboxService.class);

    @Autowired
    private TimeboxRepository timeboxRepository;

    @Autowired
    private EventService eventService;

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
}
