package hourglass.backend.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import hourglass.backend.dtos.FixedEventDTO;
import hourglass.backend.dtos.TimeboxDTO;
import hourglass.backend.dtos.TodoItemDTO;
import hourglass.backend.dtos.UserDTO;
import hourglass.backend.entities.Event;
import hourglass.backend.entities.FixedEvent;
import hourglass.backend.entities.Timebox;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.entities.User;
import hourglass.backend.repositories.TodoItemRepository;
import hourglass.backend.repositories.UserRepository;

/**
 * Utility class for converting between Entity objects and DTO objects
 * Uses repositories to fetch related entities from database
 */
@Component
public class Mapper {

    @Autowired
    private static UserRepository userRepository;

    @Autowired
    private static TodoItemRepository todoItemRepository;

    // Private constructor to prevent instantiation
    private Mapper() {
    }

    // ========== Helper Methods for Event ==========

    /**
     * Sets common Event fields from DTO values to entity
     */
    private static void setEventFields(Event event, String name, String description,
                                       java.time.LocalDateTime startDateTime,
                                       java.time.LocalDateTime endDateTime,
                                       String location, int color,
                                       hourglass.backend.entities.Category category,
                                       Long userId) {
        event.setName(name);
        event.setDescription(description);
        event.setStartDateTime(startDateTime);
        event.setEndDateTime(endDateTime);
        event.setLocation(location);
        event.setColor(color);
        event.setCategory(category);

        // Fetch and set User from database
        if (userId != null) {
            User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
            event.setUser(user);
        }
    }

    // ========== FixedEvent Mappings ==========

    /**
     * Converts FixedEventDTO to FixedEvent entity
     * Fetches User from database using userId
     */
    public static FixedEvent toEntity(FixedEventDTO dto) {
        if (dto == null) {
            return null;
        }

        FixedEvent fixedEvent = new FixedEvent();
        fixedEvent.setId(dto.id());

        // Set common Event fields
        setEventFields(fixedEvent, dto.name(), dto.description(), dto.startDateTime(),
                      dto.endDateTime(), dto.location(), dto.color(), dto.category(), dto.userId());

        // Set FixedEvent-specific fields
        fixedEvent.setRepeatSchedule(dto.repeatSchedule());

        return fixedEvent;
    }

    /**
     * Converts FixedEvent entity to FixedEventDTO
     */
    public static FixedEventDTO toDTO(FixedEvent entity) {
        if (entity == null) {
            return null;
        }

        return new FixedEventDTO(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getStartDateTime(),
            entity.getEndDateTime(),
            entity.getLocation(),
            entity.getColor(),
            entity.getCategory(),
            entity.getRepeatSchedule(),
            entity.getUser() != null ? entity.getUser().getId() : null
        );
    }

    // ========== Timebox Mappings ==========

    /**
     * Converts TimeboxDTO to Timebox entity
     * Fetches User and TodoItem from database using their IDs
     */
    public static Timebox toEntity(TimeboxDTO dto) {
        if (dto == null) {
            return null;
        }

        Timebox timebox = new Timebox();
        timebox.setId(dto.id());

        // Set common Event fields
        setEventFields(timebox, dto.name(), dto.description(), dto.startDateTime(),
                      dto.endDateTime(), dto.location(), dto.color(), dto.category(), dto.userId());

        // Fetch and set TodoItem from database
        if (dto.todoItemId() != null) {
            TodoItem todoItem = todoItemRepository.findById(dto.todoItemId())
                .orElseThrow(() -> new RuntimeException("TodoItem not found with id: " + dto.todoItemId()));
            timebox.setTodoItem(todoItem);
        }

        return timebox;
    }

    /**
     * Converts Timebox entity to TimeboxDTO
     */
    public static TimeboxDTO toDTO(Timebox entity) {
        if (entity == null) {
            return null;
        }

        return new TimeboxDTO(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getStartDateTime(),
            entity.getEndDateTime(),
            entity.getLocation(),
            entity.getColor(),
            entity.getCategory(),
            entity.getTodoItem() != null ? entity.getTodoItem().getId() : null,
            entity.getUser() != null ? entity.getUser().getId() : null
        );
    }

    // ========== TodoItem Mappings ==========

    /**
     * Converts TodoItemDTO to TodoItem entity
     * Fetches User from database using userId
     */
    public static TodoItem toEntity(TodoItemDTO dto) {
        if (dto == null) {
            return null;
        }

        // Fetch User from database
        User user = null;
        if (dto.userId() != null) {
            user = userRepository.findById(dto.userId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.userId()));
        }

        TodoItem todoItem = new TodoItem(
            dto.name(),
            dto.notes(),
            dto.category(),
            dto.priority(),
            dto.status(),
            dto.deadline(),
            dto.progress(),
            dto.requiredTime(),
            user
        );
        todoItem.setId(dto.id());

        return todoItem;
    }

    /**
     * Converts TodoItem entity to TodoItemDTO
     */
    public static TodoItemDTO toDTO(TodoItem entity) {
        if (entity == null) {
            return null;
        }

        return new TodoItemDTO(
            entity.getId(),
            entity.getName(),
            entity.getNotes(),
            entity.getCategory(),
            entity.getPriority(),
            entity.getStatus(),
            entity.getDeadline(),
            entity.getProgress(),
            entity.getRequiredTime(),
            entity.getUser() != null ? entity.getUser().getId() : null
        );
    }

    // ========== User Mappings ==========

    /**
     * Converts UserDTO to User entity
     */
    public static User toEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }

        User user = new User();
        user.setId(dto.id());
        user.setUsername(dto.username());

        return user;
    }

    /**
     * Converts User entity to UserDTO
     */
    public static UserDTO toDTO(User entity) {
        if (entity == null) {
            return null;
        }

        return new UserDTO(
            entity.getId(),
            entity.getUsername()
        );
    }
}
