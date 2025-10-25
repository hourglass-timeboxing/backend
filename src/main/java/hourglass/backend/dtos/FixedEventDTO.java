package hourglass.backend.dtos;

import hourglass.backend.entities.Category;
import hourglass.backend.entities.RepeatSchedule;

import java.time.LocalDateTime;

public record FixedEventDTO(
    Long id,
    String name,
    String description,
    LocalDateTime startDateTime,
    LocalDateTime endDateTime,
    String location,
    Long color,
    Category category,
    RepeatSchedule repeatSchedule,
    Long userId
) {}
