package hourglass.backend.aienv;

import hourglass.backend.entities.FixedEvent;
import hourglass.backend.entities.Timebox;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.repositories.FixedEventRepository;
import hourglass.backend.repositories.TimeboxRepository;
import hourglass.backend.repositories.TodoItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class PromptGenerator {

    @Autowired
    private StaticConstraints staticConstraints;

    @Autowired
    private TodoItemRepository todoItemRepository;

    @Autowired
    private FixedEventRepository fixedEventRepository;

    @Autowired
    private TimeboxRepository timeboxRepository;

    public String constructEventPrompt(Long userId, String eventPrompt) {
        // Calculate the end of the relevant period
        LocalDateTime periodEndTime = LocalDateTime.now().plusDays(staticConstraints.getRelevantDays());

        // Retrieve all TodoItems for the user
        List<TodoItem> todoItems = todoItemRepository.findByUserId(userId);

        // Retrieve FixedEvents with start date before the period end time
        List<FixedEvent> fixedEvents = fixedEventRepository.findByUserIdAndStartDateTimeBefore(userId, periodEndTime);

        // Retrieve Timeboxes with start date before the period end time
        List<Timebox> timeboxes = timeboxRepository.findByUserIdAndStartDateTimeBefore(userId, periodEndTime);

        // Construct the prompt
        StringBuilder prompt = new StringBuilder();

        // Rescheduling task description:
        prompt.append("Your task:\n");
        prompt.append(staticConstraints.getGenericReschedulingPrompt()).append("\n\n");

        // Add static constraints
        prompt.append("Your constraints are:\n");
        prompt.append(staticConstraints.getHardConstraintsPrompt()).append("\n\n");

        // Add database scheme
        prompt.append("Database Schema:\n");
        prompt.append(staticConstraints.getDatabaseScheme()).append("\n\n");


        // Add user data
        prompt.append("Current User Data:\n\n");

        // Add TodoItems
        prompt.append("TodoItems (").append(todoItems.size()).append(" total):\n");
        for (TodoItem item : todoItems) {
            prompt.append("  - ID: ").append(item.getId())
                  .append(", Name: ").append(item.getName())
                  .append(", Status: ").append(item.getStatus())
                  .append(", Progress: ").append(item.getProgress())
                  .append(", Priority: ").append(item.getPriority())
                  .append(", Deadline: ").append(item.getDeadline())
                  .append(", RequredTime: ").append(item.getRequiredTime())
                  .append("\n");
        }
        prompt.append("\n");

        // Add FixedEvents
        prompt.append("FixedEvents (").append(fixedEvents.size()).append(" within relevant period):\n");
        for (FixedEvent event : fixedEvents) {
            prompt.append("  - ID: ").append(event.getId())
                  .append(", Name: ").append(event.getName())
                  .append(", Start: ").append(event.getStartDateTime())
                  .append(", End: ").append(event.getEndDateTime())
                  .append(", Repeat: ").append(event.getRepeatSchedule())
                  .append("\n");
        }
        prompt.append("\n");

        // Add Timeboxes
        prompt.append("Timeboxes (").append(timeboxes.size()).append(" within relevant period):\n");
        for (Timebox timebox : timeboxes) {
            prompt.append("  - ID: ").append(timebox.getId())
                  .append(", Name: ").append(timebox.getName())
                  .append(", Start: ").append(timebox.getStartDateTime())
                  .append(", End: ").append(timebox.getEndDateTime())
                  .append(", TodoItem ID: ").append(timebox.getTodoItem().getId())
                  .append("\n");
        }
        prompt.append("\n");

        // Add user's event prompt
        prompt.append("Additionally consider the following directive:\n");
        prompt.append(eventPrompt);

        return prompt.toString();
    }
}
