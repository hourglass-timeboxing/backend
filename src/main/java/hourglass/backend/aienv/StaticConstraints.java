package hourglass.backend.aienv;

import org.springframework.stereotype.Component;

@Component
public class StaticConstraints {

    private static final Long MAX_TIMEBOX_LENGTH = 720L; // in minutes
    private static final Long RELEVANT_DAYS = 14L; // including and starting at current day
    private static final String EDIT_SCOPE = "TodoItems: status is not done, progress is not 1; FixedEvent: cannot be edited and associated TodoItem cannot be edited; Timebox: can be edited and assciated TodoItems can also be edited";
    
    public static final String DATABASE_SCHEME = "scheme placeholder";
    public static final String GENERIC_RESCHEDULING_PROMPT = "xxx do rescheduling xxx";
    
    public Long getMaxTimeboxLength() {
        return MAX_TIMEBOX_LENGTH;
    }

    public Long getRelevantDays() {
        return RELEVANT_DAYS;
    }

    public String getEditScope() {
        return EDIT_SCOPE;
    }

    public String getDatabaseScheme() {
        return DATABASE_SCHEME;
    }

    public String getGenericReschedulingPrompt() {
        return GENERIC_RESCHEDULING_PROMPT;
    }

    public String getHardConstraintsPrompt() {
        StringBuilder prompt = new StringBuilder();

        prompt.append("System Constraints and Guidelines:\n\n");

        prompt.append("1. Maximum Timebox Duration:\n");
        prompt.append("   - Each timebox can have a maximum length of ")
              .append(MAX_TIMEBOX_LENGTH)
              .append(" minutes (")
              .append(MAX_TIMEBOX_LENGTH / 60)
              .append(" hours).\n");
        prompt.append("   - When scheduling tasks, ensure no single timebox exceeds this limit.\n\n");

        prompt.append("2. Relevant Time Window:\n");
        prompt.append("   - Consider events and tasks within the next ")
              .append(RELEVANT_DAYS)
              .append(" days, starting from today and only timeboxes which overlap the current time or are scheduled in the future.\n");
        prompt.append("   - Focus scheduling and planning within this timeframe.\n\n");

        prompt.append("3. Edit Scope Rules:\n");
        prompt.append("   ").append(EDIT_SCOPE).append("\n");
        prompt.append("   Summary:\n");
        prompt.append("   - TodoItems: Only editable if status is not 'done' and progress is not 1 (100%).\n");
        prompt.append("   - FixedEvents: Cannot be modified. Associated TodoItems also cannot be edited.\n");
        prompt.append("   - Timeboxes: Fully editable, including their associated TodoItems.\n\n");

        prompt.append("Please adhere to these constraints when processing user requests for scheduling, editing, or managing tasks and events.");

        return prompt.toString();
    }

}
