package hourglass.backend.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hourglass.backend.dtos.AiRescheduleResponseDTO;
import hourglass.backend.dtos.FixedEventDTO;
import hourglass.backend.entities.FixedEvent;
import hourglass.backend.services.FixedEventService;
import hourglass.backend.utils.Mapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/fixed-events")
@Tag(name = "FixedEvent", description = "FixedEvent management APIs - Manage recurring calendar events")
public class FixedEventController {

    private static final Logger log = LoggerFactory.getLogger(FixedEventController.class);

    @Autowired
    private FixedEventService fixedEventService;

    @Autowired
    private Mapper mapper;

    @Operation(summary = "Get FixedEvent by ID", description = "Retrieves a specific recurring event by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "FixedEvent found", content = @Content(schema = @Schema(implementation = FixedEventDTO.class), examples = @ExampleObject(value = "{\"id\":1,\"name\":\"Team Meeting\",\"description\":\"Weekly standup\",\"startDateTime\":\"2025-10-26T10:00:00\",\"endDateTime\":\"2025-10-26T11:00:00\",\"location\":\"Office\",\"color\":4285990132,\"category\":\"WORK\",\"userId\":1,\"repeatSchedule\":\"WEEK\"}"))),
        @ApiResponse(responseCode = "404", description = "FixedEvent not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<FixedEventDTO> getById(@Parameter(description = "FixedEvent ID", example = "1") @PathVariable Long id) {
        log.info("GET /api/fixed-events/{} - Get FixedEvent by ID", id);
        FixedEvent fixedEvent = fixedEventService.getById(id);
        FixedEventDTO responseDTO = mapper.toDTO(fixedEvent);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Create FixedEvent", description = "Creates a new recurring event")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "FixedEvent created", content = @Content(schema = @Schema(implementation = FixedEventDTO.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<FixedEventDTO> createFixedEvent(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "FixedEvent to create", content = @Content(schema = @Schema(implementation = FixedEventDTO.class), examples = @ExampleObject(value = "{\"name\":\"Team Meeting\",\"description\":\"Weekly standup\",\"startDateTime\":\"2025-10-26T10:00:00\",\"endDateTime\":\"2025-10-26T11:00:00\",\"location\":\"Office\",\"color\":4285990132,\"category\":\"WORK\",\"userId\":1,\"repeatSchedule\":\"WEEK\"}")))
        @Valid @RequestBody FixedEventDTO fixedEventDTO) {
        log.info("POST /api/fixed-events - Create new FixedEvent");
        FixedEvent fixedEvent = mapper.toEntity(fixedEventDTO);
        FixedEvent createdEvent = fixedEventService.createFixedEvent(fixedEvent);
        FixedEventDTO responseDTO = mapper.toDTO(createdEvent);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(summary = "Update FixedEvent", description = "Updates an existing recurring event")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "FixedEvent updated", content = @Content(schema = @Schema(implementation = FixedEventDTO.class))),
        @ApiResponse(responseCode = "404", description = "FixedEvent not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<FixedEventDTO> updateFixedEvent(
            @Parameter(description = "FixedEvent ID", example = "1") @PathVariable Long id,
            @Valid @RequestBody FixedEventDTO fixedEventDTO) {
        log.info("PUT /api/fixed-events/{} - Update FixedEvent", id);
        FixedEvent fixedEvent = mapper.toEntity(fixedEventDTO);
        fixedEvent.setId(id);
        FixedEvent updatedEvent = fixedEventService.updateFixedEvent(fixedEvent);
        FixedEventDTO responseDTO = mapper.toDTO(updatedEvent);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Delete FixedEvent", description = "Deletes a recurring event by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "FixedEvent deleted"),
        @ApiResponse(responseCode = "404", description = "FixedEvent not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFixedEvent(@Parameter(description = "FixedEvent ID", example = "1") @PathVariable Long id) {
        log.info("DELETE /api/fixed-events/{} - Delete FixedEvent", id);
        fixedEventService.deleteFixedEvent(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Create FixedEvent with AI Reschedule", description = "Creates a new fixed event and triggers AI rescheduling")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "FixedEvent created and AI reschedule triggered",
            content = @Content(schema = @Schema(implementation = AiRescheduleResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping("/ai-reschedule")
    public ResponseEntity<AiRescheduleResponseDTO> createFixedEventAiReschedule(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "FixedEvent to create",
            content = @Content(schema = @Schema(implementation = FixedEventDTO.class)))
        @Valid @RequestBody FixedEventDTO fixedEventDTO) {
        log.info("POST /api/fixed-events/ai-reschedule - Create FixedEvent with AI Reschedule");
        FixedEvent fixedEvent = mapper.toEntity(fixedEventDTO);
        AiRescheduleResponseDTO response = fixedEventService.createFixedEventAiReschedule(fixedEvent);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Update FixedEvent with AI Reschedule", description = "Updates an existing fixed event and triggers AI rescheduling")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "FixedEvent updated and AI reschedule triggered",
            content = @Content(schema = @Schema(implementation = AiRescheduleResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "FixedEvent not found")
    })
    @PutMapping("/{id}/ai-reschedule")
    public ResponseEntity<AiRescheduleResponseDTO> updateFixedEventAiReschedule(
            @Parameter(description = "FixedEvent ID", example = "1") @PathVariable Long id,
            @Valid @RequestBody FixedEventDTO fixedEventDTO) {
        log.info("PUT /api/fixed-events/{}/ai-reschedule - Update FixedEvent with AI Reschedule", id);
        FixedEvent fixedEvent = mapper.toEntity(fixedEventDTO);
        fixedEvent.setId(id);
        AiRescheduleResponseDTO response = fixedEventService.updateFixedEventAiReschedule(fixedEvent);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete FixedEvent with AI Reschedule", description = "Deletes a fixed event and triggers AI rescheduling")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "FixedEvent deleted and AI reschedule triggered",
            content = @Content(schema = @Schema(implementation = AiRescheduleResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "FixedEvent not found")
    })
    @DeleteMapping("/{id}/ai-reschedule")
    public ResponseEntity<AiRescheduleResponseDTO> deleteFixedEventAiReschedule(
            @Parameter(description = "FixedEvent ID", example = "1") @PathVariable Long id) {
        log.info("DELETE /api/fixed-events/{}/ai-reschedule - Delete FixedEvent with AI Reschedule", id);
        AiRescheduleResponseDTO response = fixedEventService.deleteFixedEventAiReschedule(id);
        return ResponseEntity.ok(response);
    }
}
