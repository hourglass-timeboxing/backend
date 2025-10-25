package hourglass.backend.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class Timebox {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "todo_id", nullable = false)
    private TodoItem todoItem;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    // Constructors
    public Timebox() {
    }

    public Timebox(TodoItem todoItem, Event event) {
        this.todoItem = todoItem;
        this.event = event;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public TodoItem getTodoItem() {
        return todoItem;
    }

    public Event getEvent() {
        return event;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setTodoItem(TodoItem todoItem) {
        this.todoItem = todoItem;
    }

    public void setEvent(Event event) {
        this.event = event;
    }
}
