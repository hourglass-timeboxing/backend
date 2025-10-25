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

import hourglass.backend.dtos.TimeboxDTO;
import hourglass.backend.entities.Timebox;
import hourglass.backend.services.TimeboxService;
import hourglass.backend.utils.Mapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/timeboxes")
public class TimeboxController {

    private static final Logger log = LoggerFactory.getLogger(TimeboxController.class);

    @Autowired
    private TimeboxService timeboxService;

    @PostMapping
    public ResponseEntity<TimeboxDTO> createTimebox(@Valid @RequestBody TimeboxDTO timeboxDTO) {
        log.info("POST /api/timeboxes - Create new Timebox");
        Timebox timebox = Mapper.toEntity(timeboxDTO);
        Timebox createdTimebox = timeboxService.createTimebox(timebox);
        TimeboxDTO responseDTO = Mapper.toDTO(createdTimebox);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TimeboxDTO> updateTimebox(
            @PathVariable Long id,
            @Valid @RequestBody TimeboxDTO timeboxDTO) {
        log.info("PUT /api/timeboxes/{} - Update Timebox", id);
        Timebox timebox = Mapper.toEntity(timeboxDTO);
        timebox.setId(id);
        Timebox updatedTimebox = timeboxService.updateTimebox(timebox);
        TimeboxDTO responseDTO = Mapper.toDTO(updatedTimebox);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTimebox(@PathVariable Long id) {
        log.info("DELETE /api/timeboxes/{} - Delete Timebox", id);
        timeboxService.deleteTimebox(id);
        return ResponseEntity.noContent().build();
    }
}
