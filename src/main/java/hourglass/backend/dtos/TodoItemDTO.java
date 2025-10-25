package hourglass.backend.dtos;

import hourglass.backend.entities.Category;
import hourglass.backend.entities.TodoPriority;
import hourglass.backend.entities.TodoStatus;

import java.time.LocalDateTime;

public class TodoItemDTO {

    private Long id;
    private String name;
    private String notes;
    private Category category;
    private TodoPriority priority;
    private TodoStatus status;
    private LocalDateTime deadline;
    private float progress;
    private int requiredTime;
    private Long userId;

    public TodoItemDTO() {
    }

    public TodoItemDTO(Long id, String name, String notes, Category category, TodoPriority priority,
                       TodoStatus status, LocalDateTime deadline, float progress, int requiredTime, Long userId) {
        this.id = id;
        this.name = name;
        this.notes = notes;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.deadline = deadline;
        this.progress = progress;
        this.requiredTime = requiredTime;
        this.userId = userId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public TodoPriority getPriority() {
        return priority;
    }

    public void setPriority(TodoPriority priority) {
        this.priority = priority;
    }

    public TodoStatus getStatus() {
        return status;
    }

    public void setStatus(TodoStatus status) {
        this.status = status;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public float getProgress() {
        return progress;
    }

    public void setProgress(float progress) {
        this.progress = progress;
    }

    public int getRequiredTime() {
        return requiredTime;
    }

    public void setRequiredTime(int requiredTime) {
        this.requiredTime = requiredTime;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
