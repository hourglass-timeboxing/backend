package hourglass.backend.services;

import hourglass.backend.aienv.PromptGenerator;
import hourglass.backend.dtos.AiRescheduleResponseDTO;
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

    @Autowired
    private ClaudeApiService claudeApiService;

    @Autowired
    private PromptGenerator promptGenerator;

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

    public AiRescheduleResponseDTO updateTodoItemAiReschedule(Long id, TodoItem todoItem) {
        // Call existing update method
        TodoItem updatedTodoItem = update(id, todoItem);

        // Generate prompt for AI rescheduling
        Long userId = updatedTodoItem.getUser().getId();
        String eventPrompt = String.format("TodoItem '%s' with id %d has been updated - priority: %s, status: %s, deadline: %s, required time: %d minutes",
                updatedTodoItem.getName(),
                updatedTodoItem.getId(),
                updatedTodoItem.getPriority(),
                updatedTodoItem.getStatus(),
                updatedTodoItem.getDeadline(),
                updatedTodoItem.getRequiredTime());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Send prompt to AI service and return the response
        return claudeApiService.rescheduleWithClaude(prompt, 4096, userId);
    }

    public AiRescheduleResponseDTO deleteTodoItemAiReschedule(Long id) {
        // Get the todo item before deletion for generating the prompt
        TodoItem existingTodoItem = getById(id);

        // Generate prompt for AI rescheduling before deletion
        Long userId = existingTodoItem.getUser().getId();
        String eventPrompt = String.format("TodoItem '%s' (with id %d) (priority: %s, status: %s, deadline: %s) has been deleted",
                existingTodoItem.getName(),
                existingTodoItem.getId(),
                existingTodoItem.getPriority(),
                existingTodoItem.getStatus(),
                existingTodoItem.getDeadline());

        String prompt = promptGenerator.constructEventPrompt(userId, eventPrompt);

        // Call existing delete method
        delete(id);

        // Send prompt to AI service and return the response
        return claudeApiService.rescheduleWithClaude(prompt, 4096, userId);
    }
}
