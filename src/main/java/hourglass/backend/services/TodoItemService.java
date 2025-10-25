package hourglass.backend.services;

import hourglass.backend.entities.Timebox;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.repositories.TimeboxRepository;
import hourglass.backend.repositories.TodoItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoItemService {

    @Autowired
    private TodoItemRepository todoItemRepository;

    @Autowired
    private TimeboxRepository timeboxRepository;

    public TodoItem getById(Long id) {
        return todoItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TodoItem not found with id: " + id));
    }

    public TodoItem create(TodoItem todoItem) {
        return todoItemRepository.save(todoItem);
    }

    public TodoItem update(Long id, TodoItem todoItem) {
        TodoItem existingTodoItem = todoItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TodoItem not found with id: " + id));

        existingTodoItem.setName(todoItem.getName());
        existingTodoItem.setNotes(todoItem.getNotes());
        existingTodoItem.setCategory(todoItem.getCategory());
        existingTodoItem.setPriority(todoItem.getPriority());
        existingTodoItem.setStatus(todoItem.getStatus());
        existingTodoItem.setDeadline(todoItem.getDeadline());
        existingTodoItem.setProgress(todoItem.getProgress());
        existingTodoItem.setRequiredTime(todoItem.getRequiredTime());
        existingTodoItem.setUser(todoItem.getUser());

        return todoItemRepository.save(existingTodoItem);
    }

    public void delete(Long id) {
        if (!todoItemRepository.existsById(id)) {
            throw new RuntimeException("TodoItem not found with id: " + id);
        }
        todoItemRepository.deleteById(id);
    }

    public List<Timebox> getTimeboxesByTodoItemId(Long todoItemId) {
        return timeboxRepository.findByTodoItemId(todoItemId);
    }
}
