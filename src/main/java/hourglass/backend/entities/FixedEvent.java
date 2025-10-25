package hourglass.backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.validation.constraints.NotNull;

@Entity
public class FixedEvent extends Event {

    @NotNull
    @Enumerated(EnumType.STRING)
    private RepeatSchedule repeatSchedule;

    // Constructors
    public FixedEvent() {
        super();
    }

    public FixedEvent(String name, String description, LocalDateTime startDateTime,
                      LocalDateTime endDateTime, String location, long color,
                      Category category, User user, RepeatSchedule repeatSchedule) {
        super(name, description, startDateTime, endDateTime, location, color, category, user);
        this.repeatSchedule = repeatSchedule;
    }

    // Getters
    public RepeatSchedule getRepeatSchedule() {
        return repeatSchedule;
    }

    // Setters
    public void setRepeatSchedule(RepeatSchedule repeatSchedule) {
        this.repeatSchedule = repeatSchedule;
    }
}
