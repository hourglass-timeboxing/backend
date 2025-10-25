package hourglass.backend.controllers;

import hourglass.backend.dtos.TimeboxDTO;
import hourglass.backend.dtos.TodoItemDTO;
import hourglass.backend.entities.Timebox;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.services.TodoItemService;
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
@RequestMapping("/api/todoitems")
public class TodoItemController {

    private static final Logger log = LoggerFactory.getLogger(TodoItemController.class);

    @Autowired
    private TodoItemService todoItemService;

    @PostMapping
    public ResponseEntity<TodoItemDTO> create(@RequestBody TodoItemDTO todoItemDTO) {
        log.info("POST /api/todoitems - Create new TodoItem");
        TodoItem todoItem = Mapper.toEntity(todoItemDTO);
        TodoItem createdTodoItem = todoItemService.create(todoItem);
        TodoItemDTO responseDTO = Mapper.toDTO(createdTodoItem);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoItemDTO> update(@PathVariable Long id, @RequestBody TodoItemDTO todoItemDTO) {
        log.info("PUT /api/todoitems/{} - Update TodoItem", id);
        TodoItem todoItem = Mapper.toEntity(todoItemDTO);
        TodoItem updatedTodoItem = todoItemService.update(id, todoItem);
        TodoItemDTO responseDTO = Mapper.toDTO(updatedTodoItem);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("DELETE /api/todoitems/{} - Delete TodoItem", id);
        todoItemService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/timeboxes")
    public ResponseEntity<List<TimeboxDTO>> getTimeboxes(@PathVariable Long id) {
        log.info("GET /api/todoitems/{}/timeboxes - Get Timeboxes for TodoItem", id);
        List<Timebox> timeboxes = todoItemService.getTimeboxesByTodoItemId(id);
        List<TimeboxDTO> timeboxDTOs = timeboxes.stream()
                .map(Mapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(timeboxDTOs);
    }
}
