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
import hourglass.backend.dtos.TimeboxDTO;
import hourglass.backend.entities.Timebox;
import hourglass.backend.services.TimeboxService;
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
@RequestMapping("/api/timeboxes")
@Tag(name = "Timebox", description = "Timebox management APIs - Schedule time blocks for todo items")
public class TimeboxController {

    private static final Logger log = LoggerFactory.getLogger(TimeboxController.class);

    @Autowired
    private TimeboxService timeboxService;

    @Autowired
    private Mapper mapper;

    @Operation(summary = "Get Timebox by ID", description = "Retrieves a scheduled time block by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Timebox found", content = @Content(schema = @Schema(implementation = TimeboxDTO.class), examples = @ExampleObject(value = "{\"id\":26,\"name\":\"Timebox: ML Vorlesung\",\"description\":\"Scheduled time\",\"startDateTime\":\"2025-10-27T14:00:00\",\"endDateTime\":\"2025-10-27T16:00:00\",\"location\":\"Home\",\"color\":4278190335,\"category\":\"UNIVERSITY\",\"userId\":1,\"todoItemId\":2}"))),
        @ApiResponse(responseCode = "404", description = "Timebox not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TimeboxDTO> getById(@Parameter(description = "Timebox ID", example = "26") @PathVariable Long id) {
        log.info("GET /api/timeboxes/{} - Get Timebox by ID", id);
        Timebox timebox = timeboxService.getById(id);
        TimeboxDTO responseDTO = mapper.toDTO(timebox);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Create Timebox", description = "Creates a new scheduled time block for a todo item")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Timebox created", content = @Content(schema = @Schema(implementation = TimeboxDTO.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<TimeboxDTO> createTimebox(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Timebox to create", content = @Content(schema = @Schema(implementation = TimeboxDTO.class), examples = @ExampleObject(value = "{\"name\":\"Timebox: Study Session\",\"description\":\"Scheduled time\",\"startDateTime\":\"2025-10-27T14:00:00\",\"endDateTime\":\"2025-10-27T16:00:00\",\"location\":\"Library\",\"color\":4278190335,\"category\":\"UNIVERSITY\",\"userId\":1,\"todoItemId\":2}")))
        @Valid @RequestBody TimeboxDTO timeboxDTO) {
        log.info("POST /api/timeboxes - Create new Timebox");
        Timebox timebox = mapper.toEntity(timeboxDTO);
        Timebox createdTimebox = timeboxService.createTimebox(timebox);
        TimeboxDTO responseDTO = mapper.toDTO(createdTimebox);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(summary = "Update Timebox", description = "Updates an existing time block")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Timebox updated", content = @Content(schema = @Schema(implementation = TimeboxDTO.class))),
        @ApiResponse(responseCode = "404", description = "Timebox not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TimeboxDTO> updateTimebox(
            @Parameter(description = "Timebox ID", example = "26") @PathVariable Long id,
            @Valid @RequestBody TimeboxDTO timeboxDTO) {
        log.info("PUT /api/timeboxes/{} - Update Timebox", id);
        Timebox timebox = mapper.toEntity(timeboxDTO);
        timebox.setId(id);
        Timebox updatedTimebox = timeboxService.updateTimebox(timebox);
        TimeboxDTO responseDTO = mapper.toDTO(updatedTimebox);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Delete Timebox", description = "Deletes a time block by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Timebox deleted"),
        @ApiResponse(responseCode = "404", description = "Timebox not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTimebox(@Parameter(description = "Timebox ID", example = "26") @PathVariable Long id) {
        log.info("DELETE /api/timeboxes/{} - Delete Timebox", id);
        timeboxService.deleteTimebox(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Create Timebox with AI Reschedule", description = "Creates a new timebox and triggers AI rescheduling")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Timebox created and AI reschedule triggered",
            content = @Content(schema = @Schema(implementation = AiRescheduleResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping("/ai-reschedule")
    public ResponseEntity<AiRescheduleResponseDTO> createTimeboxAiReschedule(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Timebox to create",
            content = @Content(schema = @Schema(implementation = TimeboxDTO.class)))
        @Valid @RequestBody TimeboxDTO timeboxDTO) {
        log.info("POST /api/timeboxes/ai-reschedule - Create Timebox with AI Reschedule");
        Timebox timebox = mapper.toEntity(timeboxDTO);
        AiRescheduleResponseDTO response = timeboxService.createTimeboxAiReschedule(timebox);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Update Timebox with AI Reschedule", description = "Updates an existing timebox and triggers AI rescheduling")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Timebox updated and AI reschedule triggered",
            content = @Content(schema = @Schema(implementation = AiRescheduleResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Timebox not found")
    })
    @PutMapping("/{id}/ai-reschedule")
    public ResponseEntity<AiRescheduleResponseDTO> updateTimeboxAiReschedule(
            @Parameter(description = "Timebox ID", example = "26") @PathVariable Long id,
            @Valid @RequestBody TimeboxDTO timeboxDTO) {
        log.info("PUT /api/timeboxes/{}/ai-reschedule - Update Timebox with AI Reschedule", id);
        Timebox timebox = mapper.toEntity(timeboxDTO);
        timebox.setId(id);
        AiRescheduleResponseDTO response = timeboxService.updateTimeboxAiReschedule(timebox);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete Timebox with AI Reschedule", description = "Deletes a timebox and triggers AI rescheduling")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Timebox deleted and AI reschedule triggered",
            content = @Content(schema = @Schema(implementation = AiRescheduleResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Timebox not found")
    })
    @DeleteMapping("/{id}/ai-reschedule")
    public ResponseEntity<AiRescheduleResponseDTO> deleteTimeboxAiReschedule(
            @Parameter(description = "Timebox ID", example = "26") @PathVariable Long id) {
        log.info("DELETE /api/timeboxes/{}/ai-reschedule - Delete Timebox with AI Reschedule", id);
        AiRescheduleResponseDTO response = timeboxService.deleteTimeboxAiReschedule(id);
        return ResponseEntity.ok(response);
    }
}
