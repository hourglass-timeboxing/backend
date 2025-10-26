package hourglass.backend.controllers;

import hourglass.backend.dtos.AiRescheduleResponseDTO;
import hourglass.backend.dtos.TimeboxDTO;
import hourglass.backend.dtos.TodoItemDTO;
import hourglass.backend.entities.Timebox;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.services.TodoItemService;
import hourglass.backend.utils.Mapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/todoitems")
@Tag(name = "TodoItem", description = "TodoItem management APIs - Create, read, update and delete todo items")
public class TodoItemController {

    private static final Logger log = LoggerFactory.getLogger(TodoItemController.class);

    @Autowired
    private TodoItemService todoItemService;

    @Autowired
    private Mapper mapper;

    @Operation(
        summary = "Get TodoItem by ID",
        description = "Retrieves a specific todo item by its unique identifier"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "TodoItem found and returned successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TodoItemDTO.class),
                examples = @ExampleObject(
                    value = "{\"id\":1,\"name\":\"Projektdokumentation schreiben\",\"notes\":\"Technische Dokumentation erstellen\",\"category\":\"WORK\",\"priority\":\"HIGH\",\"status\":\"BACKLOG\",\"deadline\":\"2025-11-01T10:00:00\",\"progress\":0.0,\"requiredTime\":180,\"userId\":1}"
                )
            )
        ),
        @ApiResponse(responseCode = "404", description = "TodoItem not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TodoItemDTO> getById(
        @Parameter(description = "ID of the TodoItem to retrieve", required = true, example = "1")
        @PathVariable Long id
    ) {
        log.info("GET /api/todoitems/{} - Get TodoItem by ID", id);
        TodoItem todoItem = todoItemService.getById(id);
        TodoItemDTO responseDTO = mapper.toDTO(todoItem);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(
        summary = "Create a new TodoItem",
        description = "Creates a new todo item with the provided details"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "TodoItem created successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TodoItemDTO.class),
                examples = @ExampleObject(
                    value = "{\"id\":1,\"name\":\"Projektdokumentation schreiben\",\"notes\":\"Technische Dokumentation erstellen\",\"category\":\"WORK\",\"priority\":\"HIGH\",\"status\":\"BACKLOG\",\"deadline\":\"2025-11-01T10:00:00\",\"progress\":0.0,\"requiredTime\":180,\"userId\":1}"
                )
            )
        ),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<TodoItemDTO> create(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "TodoItem data to create",
            required = true,
            content = @Content(
                schema = @Schema(implementation = TodoItemDTO.class),
                examples = @ExampleObject(
                    value = "{\"name\":\"Projektdokumentation schreiben\",\"notes\":\"Technische Dokumentation erstellen\",\"category\":\"WORK\",\"priority\":\"HIGH\",\"status\":\"BACKLOG\",\"deadline\":\"2025-11-01T10:00:00\",\"progress\":0.0,\"requiredTime\":180,\"userId\":1}"
                )
            )
        )
        @RequestBody TodoItemDTO todoItemDTO
    ) {
        log.info("POST /api/todoitems - Create new TodoItem");
        TodoItem todoItem = mapper.toEntity(todoItemDTO);
        TodoItem createdTodoItem = todoItemService.create(todoItem);
        TodoItemDTO responseDTO = mapper.toDTO(createdTodoItem);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(
        summary = "Update a TodoItem",
        description = "Updates an existing todo item with new data"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "TodoItem updated successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TodoItemDTO.class)
            )
        ),
        @ApiResponse(responseCode = "404", description = "TodoItem not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TodoItemDTO> update(
        @Parameter(description = "ID of the TodoItem to update", required = true, example = "1")
        @PathVariable Long id,
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Updated TodoItem data",
            required = true,
            content = @Content(
                schema = @Schema(implementation = TodoItemDTO.class),
                examples = @ExampleObject(
                    value = "{\"name\":\"Updated Todo\",\"notes\":\"Updated notes\",\"category\":\"PERSONAL\",\"priority\":\"MEDIUM\",\"status\":\"DONE\",\"deadline\":\"2025-11-05T15:00:00\",\"progress\":1.0,\"requiredTime\":90,\"userId\":1}"
                )
            )
        )
        @RequestBody TodoItemDTO todoItemDTO
    ) {
        log.info("PUT /api/todoitems/{} - Update TodoItem", id);
        TodoItem todoItem = mapper.toEntity(todoItemDTO);
        TodoItem updatedTodoItem = todoItemService.update(id, todoItem);
        TodoItemDTO responseDTO = mapper.toDTO(updatedTodoItem);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(
        summary = "Delete a TodoItem",
        description = "Deletes a todo item by its ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "TodoItem deleted successfully"),
        @ApiResponse(responseCode = "404", description = "TodoItem not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
        @Parameter(description = "ID of the TodoItem to delete", required = true, example = "1")
        @PathVariable Long id
    ) {
        log.info("DELETE /api/todoitems/{} - Delete TodoItem", id);
        todoItemService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Get Timeboxes for a TodoItem",
        description = "Retrieves all timeboxes associated with a specific todo item"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "List of timeboxes retrieved successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TimeboxDTO.class)
            )
        )
    })
    @GetMapping("/{id}/timeboxes")
    public ResponseEntity<List<TimeboxDTO>> getTimeboxes(
        @Parameter(description = "ID of the TodoItem", required = true, example = "1")
        @PathVariable Long id
    ) {
        log.info("GET /api/todoitems/{}/timeboxes - Get Timeboxes for TodoItem", id);
        List<Timebox> timeboxes = todoItemService.getTimeboxesByTodoItemId(id);
        List<TimeboxDTO> timeboxDTOs = timeboxes.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(timeboxDTOs);
    }

    @Operation(
        summary = "Update TodoItem with AI Reschedule",
        description = "Updates an existing todo item and triggers AI rescheduling"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "TodoItem updated and AI reschedule triggered",
            content = @Content(schema = @Schema(implementation = AiRescheduleResponseDTO.class))
        ),
        @ApiResponse(responseCode = "404", description = "TodoItem not found")
    })
    @PutMapping("/{id}/ai-reschedule")
    public ResponseEntity<AiRescheduleResponseDTO> updateTodoItemAiReschedule(
        @Parameter(description = "ID of the TodoItem to update", required = true, example = "1")
        @PathVariable Long id,
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Updated TodoItem data",
            required = true,
            content = @Content(schema = @Schema(implementation = TodoItemDTO.class))
        )
        @RequestBody TodoItemDTO todoItemDTO
    ) {
        log.info("PUT /api/todoitems/{}/ai-reschedule - Update TodoItem with AI Reschedule", id);
        TodoItem todoItem = mapper.toEntity(todoItemDTO);
        AiRescheduleResponseDTO response = todoItemService.updateTodoItemAiReschedule(id, todoItem);
        return ResponseEntity.ok(response);
    }

    @Operation(
        summary = "Delete TodoItem with AI Reschedule",
        description = "Deletes a todo item and triggers AI rescheduling"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "TodoItem deleted and AI reschedule triggered",
            content = @Content(schema = @Schema(implementation = AiRescheduleResponseDTO.class))
        ),
        @ApiResponse(responseCode = "404", description = "TodoItem not found")
    })
    @DeleteMapping("/{id}/ai-reschedule")
    public ResponseEntity<AiRescheduleResponseDTO> deleteTodoItemAiReschedule(
        @Parameter(description = "ID of the TodoItem to delete", required = true, example = "1")
        @PathVariable Long id
    ) {
        log.info("DELETE /api/todoitems/{}/ai-reschedule - Delete TodoItem with AI Reschedule", id);
        AiRescheduleResponseDTO response = todoItemService.deleteTodoItemAiReschedule(id);
        return ResponseEntity.ok(response);
    }
}
