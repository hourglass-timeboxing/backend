package hourglass.backend.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hourglass.backend.entities.FixedEvent;
import hourglass.backend.services.FixedEventService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/fixed-events")
public class FixedEventController {

    private static final Logger log = LoggerFactory.getLogger(FixedEventController.class);

    @Autowired
    private FixedEventService fixedEventService;

    @PostMapping
    public ResponseEntity<FixedEvent> createFixedEvent(@Valid @RequestBody FixedEvent fixedEvent) {
        log.info("POST /api/fixed-events - Create new FixedEvent");
        try {
            FixedEvent createdEvent = fixedEventService.createFixedEvent(fixedEvent);
            return new ResponseEntity<>(createdEvent, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error creating FixedEvent: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<FixedEvent> updateFixedEvent(
            @PathVariable Long id,
            @Valid @RequestBody FixedEvent fixedEvent) {
        log.info("PUT /api/fixed-events/{} - Update FixedEvent", id);
        try {
            // Set the ID from the path variable to ensure we're updating the correct event
            fixedEvent.setId(id);
            FixedEvent updatedEvent = fixedEventService.updateFixedEvent(fixedEvent);
            return new ResponseEntity<>(updatedEvent, HttpStatus.OK);
        } catch (RuntimeException e) {
            log.error("Error updating FixedEvent: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            log.error("Error updating FixedEvent: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFixedEvent(@PathVariable Long id) {
        log.info("DELETE /api/fixed-events/{} - Delete FixedEvent", id);
        try {
            fixedEventService.deleteFixedEvent(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            log.error("Error deleting FixedEvent: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            log.error("Error deleting FixedEvent: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
