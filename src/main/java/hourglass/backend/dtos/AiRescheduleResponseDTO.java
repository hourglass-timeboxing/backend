package hourglass.backend.dtos;

import java.util.List;

public record AiRescheduleResponseDTO(
    Long userId,
    List<TodoItemDTO> todoItems,
    List<TimeboxDTO> timeboxes,
    List<FixedEventDTO> fixedEvents
) {}
