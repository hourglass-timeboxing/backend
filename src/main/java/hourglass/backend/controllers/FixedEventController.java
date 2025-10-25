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

import hourglass.backend.dtos.FixedEventDTO;
import hourglass.backend.entities.FixedEvent;
import hourglass.backend.services.FixedEventService;
import hourglass.backend.utils.Mapper;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/fixed-events")
public class FixedEventController {

    private static final Logger log = LoggerFactory.getLogger(FixedEventController.class);

    @Autowired
    private FixedEventService fixedEventService;

    @PostMapping
    public ResponseEntity<FixedEventDTO> createFixedEvent(@Valid @RequestBody FixedEventDTO fixedEventDTO) {
        log.info("POST /api/fixed-events - Create new FixedEvent");
        FixedEvent fixedEvent = Mapper.toEntity(fixedEventDTO);
        FixedEvent createdEvent = fixedEventService.createFixedEvent(fixedEvent);
        FixedEventDTO responseDTO = Mapper.toDTO(createdEvent);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FixedEventDTO> updateFixedEvent(
            @PathVariable Long id,
            @Valid @RequestBody FixedEventDTO fixedEventDTO) {
        log.info("PUT /api/fixed-events/{} - Update FixedEvent", id);
        FixedEvent fixedEvent = Mapper.toEntity(fixedEventDTO);
        fixedEvent.setId(id);
        FixedEvent updatedEvent = fixedEventService.updateFixedEvent(fixedEvent);
        FixedEventDTO responseDTO = Mapper.toDTO(updatedEvent);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFixedEvent(@PathVariable Long id) {
        log.info("DELETE /api/fixed-events/{} - Delete FixedEvent", id);
        fixedEventService.deleteFixedEvent(id);
        return ResponseEntity.noContent().build();
    }
}
