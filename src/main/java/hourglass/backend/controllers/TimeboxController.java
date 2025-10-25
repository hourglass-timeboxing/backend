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

import hourglass.backend.entities.Timebox;
import hourglass.backend.services.TimeboxService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/timeboxes")
public class TimeboxController {

    private static final Logger log = LoggerFactory.getLogger(TimeboxController.class);

    @Autowired
    private TimeboxService timeboxService;

    @PostMapping
    public ResponseEntity<Timebox> createTimebox(@Valid @RequestBody Timebox timebox) {
        log.info("POST /api/timeboxes - Create new Timebox");
        try {
            Timebox createdTimebox = timeboxService.createTimebox(timebox);
            return new ResponseEntity<>(createdTimebox, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error creating Timebox: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Timebox> updateTimebox(
            @PathVariable Long id,
            @Valid @RequestBody Timebox timebox) {
        log.info("PUT /api/timeboxes/{} - Update Timebox", id);
        try {
            // Set the ID from the path variable to ensure we're updating the correct timebox
            timebox.setId(id);
            Timebox updatedTimebox = timeboxService.updateTimebox(timebox);
            return new ResponseEntity<>(updatedTimebox, HttpStatus.OK);
        } catch (RuntimeException e) {
            log.error("Error updating Timebox: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            log.error("Error updating Timebox: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTimebox(@PathVariable Long id) {
        log.info("DELETE /api/timeboxes/{} - Delete Timebox", id);
        try {
            timeboxService.deleteTimebox(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            log.error("Error deleting Timebox: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            log.error("Error deleting Timebox: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
