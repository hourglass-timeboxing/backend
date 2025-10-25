package hourglass.backend.services;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import hourglass.backend.entities.Event;

@Service
public class EventService {

    private static final Logger log = LoggerFactory.getLogger(EventService.class);

    /**
     * Validates that event dates are logical and consistent
     * @param startDateTime The event start date/time
     * @param endDateTime The event end date/time
     * @throws IllegalArgumentException if dates are invalid
     */
    public void validateEventDates(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            throw new IllegalArgumentException("Start date and end date cannot be null");
        }

        if (endDateTime.isBefore(startDateTime)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }

        if (startDateTime.isBefore(LocalDateTime.now().minusDays(365))) {
            log.warn("Event start date is more than a year in the past");
        }
    }

    /**
     * Validates common Event fields
     * @param event The event to validate
     * @throws IllegalArgumentException if validation fails
     */
    public void validateEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null");
        }

        validateEventDates(event.getStartDateTime(), event.getEndDateTime());

        if (event.getName() == null || event.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty");
        }

        if (event.getColor() < 0) {
            throw new IllegalArgumentException("Event color must be non-negative");
        }
    }

    /**
     * Updates common Event fields from source to target
     * @param target The event to update
     * @param source The event containing new values
     */
    public void updateEventFields(Event target, Event source) {
        target.setName(source.getName());
        target.setDescription(source.getDescription());
        target.setStartDateTime(source.getStartDateTime());
        target.setEndDateTime(source.getEndDateTime());
        target.setLocation(source.getLocation());
        target.setColor(source.getColor());
        target.setCategory(source.getCategory());
        target.setUser(source.getUser());
    }
}
