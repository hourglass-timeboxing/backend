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
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private Mapper mapper;

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getById(@PathVariable Long id) {
        log.info("GET /api/users/{} - Get User by ID", id);
        User user = userService.getById(id);
        UserDTO responseDTO = mapper.toDTO(user);
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping
    public ResponseEntity<UserDTO> create(@RequestBody UserDTO userDTO) {
        log.info("POST /api/users - Create new User");
        User user = mapper.toEntity(userDTO);
        User createdUser = userService.create(user);
        UserDTO responseDTO = mapper.toDTO(createdUser);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> update(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        log.info("PUT /api/users/{} - Update User", id);
        User user = mapper.toEntity(userDTO);
        User updatedUser = userService.update(id, user);
        UserDTO responseDTO = mapper.toDTO(updatedUser);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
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
