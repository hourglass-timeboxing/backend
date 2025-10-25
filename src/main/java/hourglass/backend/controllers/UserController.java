package hourglass.backend.controllers;

import hourglass.backend.dtos.FixedEventDTO;
import hourglass.backend.dtos.TimeboxDTO;
import hourglass.backend.dtos.TodoItemDTO;
import hourglass.backend.dtos.UserDTO;
import hourglass.backend.entities.FixedEvent;
import hourglass.backend.entities.Timebox;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.entities.User;
import hourglass.backend.services.UserService;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User", description = "User management API")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private Mapper mapper;

    @Operation(summary = "Get User by ID", description = "Retrieves a specific user by their ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User found", content = @Content(schema = @Schema(implementation = UserDTO.class), examples = @ExampleObject(value = "{\"id\":1,\"username\":\"Alice Johnson\"}"))),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getById(@Parameter(description = "User ID", example = "1") @PathVariable Long id) {
        log.info("GET /api/users/{} - Get User by ID", id);
        User user = userService.getById(id);
        UserDTO responseDTO = mapper.toDTO(user);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Get User by Username", description = "Retrieves a specific user by their username")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User found", content = @Content(schema = @Schema(implementation = UserDTO.class), examples = @ExampleObject(value = "{\"id\":1,\"username\":\"Alice Johnson\"}"))),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    @GetMapping("/username/{username}")
    public ResponseEntity<UserDTO> getByUsername(@Parameter(description = "Username", example = "Alice Johnson") @PathVariable String username) {
        log.info("GET /api/users/username/{} - Get User by Username", username);
        User user = userService.getByUsername(username);
        UserDTO responseDTO = mapper.toDTO(user);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Create User", description = "Creates a new user")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "User created", content = @Content(schema = @Schema(implementation = UserDTO.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<UserDTO> create(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "User to create", content = @Content(schema = @Schema(implementation = UserDTO.class), examples = @ExampleObject(value = "{\"username\":\"John Doe\"}")))
        @Valid @RequestBody UserDTO userDTO) {
        log.info("POST /api/users - Create new User");
        User user = mapper.toEntity(userDTO);
        User createdUser = userService.create(user);
        UserDTO responseDTO = mapper.toDTO(createdUser);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @Operation(summary = "Update User", description = "Updates an existing user")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User updated", content = @Content(schema = @Schema(implementation = UserDTO.class))),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> update(
            @Parameter(description = "User ID", example = "1") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "User to update", content = @Content(schema = @Schema(implementation = UserDTO.class), examples = @ExampleObject(value = "{\"username\":\"Jane Doe\"}")))
            @Valid @RequestBody UserDTO userDTO) {
        log.info("PUT /api/users/{} - Update User", id);
        User user = mapper.toEntity(userDTO);
        User updatedUser = userService.update(id, user);
        UserDTO responseDTO = mapper.toDTO(updatedUser);
        return ResponseEntity.ok(responseDTO);
    }

    @Operation(summary = "Delete User", description = "Deletes a user by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "User deleted"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@Parameter(description = "User ID", example = "1") @PathVariable Long id) {
        log.info("DELETE /api/users/{} - Delete User", id);
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/todoitems")
    public ResponseEntity<List<TodoItemDTO>> getTodoItems(@PathVariable Long id) {
        log.info("GET /api/users/{}/todoitems - Get TodoItems for User", id);
        List<TodoItem> todoItems = userService.getTodoItemsByUserId(id);
        List<TodoItemDTO> todoItemDTOs = todoItems.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(todoItemDTOs);
    }

    @GetMapping("/{id}/fixedevents")
    public ResponseEntity<List<FixedEventDTO>> getFixedEvents(@PathVariable Long id) {
        log.info("GET /api/users/{}/fixedevents - Get FixedEvents for User", id);
        List<FixedEvent> fixedEvents = userService.getFixedEventsByUserId(id);
        List<FixedEventDTO> fixedEventDTOs = fixedEvents.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(fixedEventDTOs);
    }

    @GetMapping("/{id}/timeboxes")
    public ResponseEntity<List<TimeboxDTO>> getTimeboxes(@PathVariable Long id) {
        log.info("GET /api/users/{}/timeboxes - Get Timeboxes for User", id);
        List<Timebox> timeboxes = userService.getTimeboxesByUserId(id);
        List<TimeboxDTO> timeboxDTOs = timeboxes.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(timeboxDTOs);
    }
}
