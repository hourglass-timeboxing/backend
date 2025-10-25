package hourglass.backend.controllers;

import hourglass.backend.dtos.TodoItemDTO;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.entities.User;
import hourglass.backend.services.TodoItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/todoitems")
public class TodoIemController {

    @Autowired
    private TodoItemService todoItemService;

    @PostMapping
    public ResponseEntity<TodoItemDTO> create(@RequestBody TodoItemDTO todoItemDTO) {
        TodoItem todoItem = convertToEntity(todoItemDTO);
        TodoItem createdTodoItem = todoItemService.create(todoItem);
        TodoItemDTO responseDTO = convertToDTO(createdTodoItem);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoItemDTO> update(@PathVariable Long id, @RequestBody TodoItemDTO todoItemDTO) {
        TodoItem todoItem = convertToEntity(todoItemDTO);
        TodoItem updatedTodoItem = todoItemService.update(id, todoItem);
        TodoItemDTO responseDTO = convertToDTO(updatedTodoItem);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        todoItemService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private TodoItem convertToEntity(TodoItemDTO dto) {
        User user = new User();
        user.setId(dto.getUserId());

        return new TodoItem(
                dto.getName(),
                dto.getNotes(),
                dto.getCategory(),
                dto.getPriority(),
                dto.getStatus(),
                dto.getDeadline(),
                dto.getProgress(),
                dto.getRequiredTime(),
                user
        );
    }

    private TodoItemDTO convertToDTO(TodoItem todoItem) {
        return new TodoItemDTO(
                todoItem.getId(),
                todoItem.getName(),
                todoItem.getNotes(),
                todoItem.getCategory(),
                todoItem.getPriority(),
                todoItem.getStatus(),
                todoItem.getDeadline(),
                todoItem.getProgress(),
                todoItem.getRequiredTime(),
                todoItem.getUser().getId()
        );
    }
}
