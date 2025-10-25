package hourglass.backend.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public final class TodoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String notes;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Category category;

    @Enumerated(EnumType.STRING)
    @NotNull
    private TodoPriority priority;

    @Enumerated(EnumType.STRING)
    @NotNull
    private TodoStatus status;

    @NotNull
    private LocalDateTime deadline;

    @NotNull
    private float progress;

    @NotNull
    private int requiredTime; // in minutes

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @NotNull
    private User user;

    @OneToMany(mappedBy = "todoItem", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
    private List<Timebox> timeboxes = new ArrayList<>();

    public TodoItem() {
        // Default constructor for JPA
    }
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

    public List<Timebox> getTimeboxes() {
        return timeboxes;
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

    public void setTimeboxes(List<Timebox> timeboxes) {
        this.timeboxes = timeboxes;
    }
}
