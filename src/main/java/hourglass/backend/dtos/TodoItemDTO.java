package hourglass.backend.dtos;

import hourglass.backend.entities.Category;
import hourglass.backend.entities.TodoPriority;
import hourglass.backend.entities.TodoStatus;

import java.time.LocalDateTime;

public record TodoItemDTO(
    Long id,
    String name,
    String notes,
    Category category,
    TodoPriority priority,
    TodoStatus status,
    LocalDateTime deadline,
    float progress,
    int requiredTime,
    Long userId
) {}
