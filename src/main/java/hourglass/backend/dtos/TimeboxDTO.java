package hourglass.backend.dtos;

import hourglass.backend.entities.Category;

import java.time.LocalDateTime;

public record TimeboxDTO(
    Long id,
    String name,
    String description,
    LocalDateTime startDateTime,
    LocalDateTime endDateTime,
    String location,
    Long color,
    Category category,
    Long todoItemId,
    Long userId
) {}
