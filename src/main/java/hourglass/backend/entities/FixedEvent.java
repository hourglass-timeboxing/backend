package hourglass.backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;

@Entity
public class FixedEvent extends Event {

    @NotNull
    private RepeatSchedule repeatSchedule;

    // Constructors
    public FixedEvent() {
        super();
    }

    public FixedEvent(String name, String description, LocalDateTime startDateTime,
                      LocalDateTime endDateTime, String location, int color,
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
