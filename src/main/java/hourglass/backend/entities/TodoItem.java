package hourglass.backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public final class TodoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String notes;

    private Category category;

    private TodoPriority priority;

    private TodoStatus status;

    private LocalDateTime deadline;

    private float progress;

    private int requiredTime; // in minutes

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public TodoItem(String name, String notes, Category category, TodoPriority priority,
                    TodoStatus status, LocalDateTime deadline, float progress, int requiredTime, User user) {
        this.name = name;
        this.notes = notes;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.deadline = deadline;
        this.progress = progress;
        this.requiredTime = requiredTime;
        this.user = user;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public Category getCategory() {
        return category;
    }

    public TodoPriority getPriority() {
        return priority;
    }

    public TodoStatus getStatus() {
        return status;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public float getProgress() {
        return progress;
    }

    public int getRequiredTime() {
        return requiredTime;
    }

    public User getUser() {
        return user;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setPriority(TodoPriority priority) {
        this.priority = priority;
    }

    public void setStatus(TodoStatus status) {
        this.status = status;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public void setProgress(float progress) {
        this.progress = progress;
    }

    public void setRequiredTime(int requiredTime) {
        this.requiredTime = requiredTime;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
