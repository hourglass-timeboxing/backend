package hourglass.backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;

@Entity
public class Timebox extends Event {

    @NotNull
    @ManyToOne(cascade = {PERSIST, REMOVE})
    @JoinColumn(name = "todo_id", nullable = false)
    private TodoItem todoItem;

    // Constructors
    public Timebox() {
        super();
    }

    public Timebox(String name, String description, LocalDateTime startDateTime,
                   LocalDateTime endDateTime, String location, Long color,
                   Category category, User user, TodoItem todoItem) {
        super(name, description, startDateTime, endDateTime, location, color, category, user);
        this.todoItem = todoItem;
    }

    // Getters
    public TodoItem getTodoItem() {
        return todoItem;
    }

    // Setters
    public void setTodoItem(TodoItem todoItem) {
        this.todoItem = todoItem;
    }
}
