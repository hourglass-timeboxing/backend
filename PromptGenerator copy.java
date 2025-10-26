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
        // Construct the prompt
        StringBuilder prompt = new StringBuilder();

        addIntroTextForPrompt(userId, prompt);
        prompt.append("\n");
        prompt.append(tasksPrompt);
        prompt.append("\n");
        prompt.append(schemePrompt);
        prompt.append("\n");
        prompt.append("Im folgenden findest du die aktuellen Daten die sich in den genannten Tabellen befinden:");
        prompt.append("\n");
        addDBDataForPrompt(userId, prompt);
        prompt.append("\n");
        prompt.append(inheritanceExplanationPrompt);
        prompt.append("\n");
        prompt.append(constraintsPrompt);
        prompt.append("\n");
        prompt.append(sqlTaskPrompt);
        
        prompt.append("\n");
        prompt.append("Additionally consider the following directive:\n");
        prompt.append(eventPrompt);

        return prompt.toString();
    }

    private void addIntroTextForPrompt(Long userId, StringBuilder prompt) {
        prompt.append("The given data is the input for an AI scheduling application. The goal is to output an SQL output (without comments in the file itself) to consider all the constraints while finding the best optimal solution for the user with id ")
        .append(userId)
        .append(". To be more precise:");
    }

    private static final String tasksPrompt = """
            Create EXACTLY one SQL file in Postgres-SQL that solves the following tasks:
            1. Schedule the fixed_events for the next 14 days of the user. The repeatSchedule enum indicates at which rate the fixed_event should be scheduled, the start and end_date_time determines on which day and time the fixed_event needs to be placed
            2. check if an existing timeboxing and fixed_event are violating any constraints (e.g. overlapping or no break in between), if so reschedule the timebox.
            3. Create new timeboxes for the user's todo_Items from the backlog for all todo_Items with a deadline.
            4. Update the user's existing timeboxes if the new scheduling requires it.
            5. reschedule if there is a conflict between an fixed_event and a new scheduled timebox.
            """;

    private static final String schemePrompt = """
            SQL-Output:
            ·      New timeboxes: INSERT in timebox and event, referenced to todo_item.id.
            ·      Updated timeboxes: UPDATE in timebox and event with new start and end times, if new scheduling requires it.
            ·      The statements for the table event must be executed before the statements for the tables fixed_event & timebox!
            ·      Update the attributes start_date_time and end_date_time in the event for an existing timebox, that has been rescheduled .
            ·      No inserts necessary for the week itself; the start and end times are stored as TIMESTAMP in Postgres.
            Example SQL statements you have to adhere:
            BEGIN;
            — Update existing time boxes
            UPDATE event SET start_date_time = '2025-10-27 08:00:00', end_date_time = '2025-10-27 10:00:00' WHERE id = 26;
            — create new time boxes
            INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id)
            VALUES ('Timebox: Projektdokumentation schreiben', 'Scheduled time for Projektdokumentation schreiben', '2025-10-27 11:15:00', '2025-10-27 14:00:00', 'Office', 4285990132, 'WORK', 1);
            INSERT INTO timebox (id, todo_id) VALUES (currval(pg_get_serial_sequence('event', 'id')), 1);
            COMMIT;
            Im folgenden ist unsere datenbankstruktur im csv style (mit Ausnahme der enums) die du verwenden musst:

            ENUM TYPES
            ·      Category AS ENUM ('WORK', 'PERSONAL', 'UNIVERISTY', 'SPORTS', 'ORGANIZATION', 'FREETIME', 'OTHER');
            ·      TodoPriority AS ENUM ('LOW', 'MEDIUM', 'HIGH');
            ·      TodoStatus AS ENUM ('BACKLOG', 'TIMEBOXED', 'DONE');
            ·      RepeatSchedule AS ENUM ('ONCE', 'DAY', 'WEEK', 'MONTH', 'YEAR');

            Table: user
            Column,Type,Collation,Nullable,Default
            id,bigint,,not null,generated by default as identity
            username,character varying(255),,not null,
            Indexes:
                "user_pkey" PRIMARY KEY, btree (id)
                "user_username_key" UNIQUE CONSTRAINT, btree (username)
            Referenced by:
                TABLE "event" CONSTRAINT "fkjfjaeyviexcv4wpgtonil2njg" FOREIGN KEY (user_id) REFERENCES "user"(id)
                TABLE "todo_item" CONSTRAINT "fkmacr2fhdrh2unxjufe1tr98su" FOREIGN KEY (user_id) REFERENCES "user"(id)
            
            Table: todo_item
            Column,Type,Collation,Nullable,Default
            progress,real,,not null,
            required_time,integer,,not null,
            deadline,timestamp(6) without time zone,,not null,
            id,bigint,,not null,generated by default as identity
            user_id,bigint,,not null,
            category,character varying(255),,not null,
            name,character varying(255),,not null,
            notes,character varying(255),,not null,
            priority,character varying(255),,not null,
            status,character varying(255),,not null,
            Indexes:
            "todo_item_pkey" PRIMARY KEY, btree (id)
            Check constraints:
            "todo_item_category_check" CHECK (category::text = ANY (ARRAY['WORK'::character varying, 'PERSONAL'::character varying, 'UNIVERSITY'::character varying, 'SPORTS'::character varying, 'ORGANIZATION'::character varying, 'FREETIME'::character varying, 'OTHER'::character varying]::text[]))
            "todo_item_priority_check" CHECK (priority::text = ANY (ARRAY['LOW'::character varying, 'MEDIUM'::character varying, 'HIGH'::character varying]::text[]))
            "todo_item_status_check" CHECK (status::text = ANY (ARRAY['BACKLOG'::character varying, 'TIMEBOXED'::character varying, 'DONE'::character varying]::text[]))
            Foreign-key constraints:
            "fkmacr2fhdrh2unxjufe1tr98su" FOREIGN KEY (user_id) REFERENCES "user"(id)
            Referenced by:
            TABLE "timebox" CONSTRAINT "fkgytaqijv3udf1jesekk5b5kdl" FOREIGN KEY (todo_id) REFERENCES todo_item(id)

            Table: event
            Column,Type,Collation,Nullable,Default
            color,bigint,,not null,
            end_date_time,timestamp(6) without time zone,,not null,
            id,bigint,,not null,generated by default as identity
            start_date_time,timestamp(6) without time zone,,not null,
            user_id,bigint,,not null,
            category,character varying(255),,not null,
            description,character varying(255),,not null,
            location,character varying(255),,not null,
            name,character varying(255),,not null,
            Indexes:
            "event_pkey" PRIMARY KEY, btree (id)
            Check constraints:
            "event_category_check" CHECK (category::text = ANY (ARRAY['WORK'::character varying, 'PERSONAL'::character varying, 'UNIVERSITY'::character varying, 'SPORTS'::character varying, 'ORGANIZATION'::character varying, 'FREETIME'::character varying, 'OTHER'::character varying]::text[]))
            Foreign-key constraints:
            "fkjfjaeyviexcv4wpgtonil2njg" FOREIGN KEY (user_id) REFERENCES "user"(id)
            Referenced by:
            TABLE "timebox" CONSTRAINT "fkbqwwttvk3jbn67deyr2itlb92" FOREIGN KEY (id) REFERENCES event(id)
            TABLE "fixed_event" CONSTRAINT "fkjbxrlxsngp8uctttso5q1jjy" FOREIGN KEY (id) REFERENCES event(id)

            Table: fixed_event
            Column,Type,Collation,Nullable,Default
            id,bigint,,not null,
            repeat_schedule,character varying(255),,not null,
            Indexes:
            "fixed_event_pkey" PRIMARY KEY, btree (id)
            Check constraints:
            "fixed_event_repeat_schedule_check" CHECK (repeat_schedule::text = ANY (ARRAY['DAY'::character varying, 'WEEK'::character varying, 'MONTH'::character varying, 'YEAR'::character varying]::text[]))
            Foreign-key constraints:
            "fkjbxrlxsngp8uctttso5q1jjy" FOREIGN KEY (id) REFERENCES event(id)

            Table: timebox
            Column,Type,Collation,Nullable,Default
            id,bigint,,not null,
            todo_id,bigint,,not null,
            Indexes:
                "timebox_pkey" PRIMARY KEY, btree (id)
            Foreign-key constraints:
                "fkbqwwttvk3jbn67deyr2itlb92" FOREIGN KEY (id) REFERENCES event(id)
                "fkgytaqijv3udf1jesekk5b5kdl" FOREIGN KEY (todo_id) REFERENCES todo_item(id)
            """;

    private void addDBDataForPrompt(Long userId, StringBuilder prompt) {
        // Calculate the end of the relevant period
        LocalDateTime periodEndTime = LocalDateTime.now().plusDays(staticConstraints.getRelevantDays());
        // Retrieve all TodoItems for the user
        List<TodoItem> todoItems = todoItemRepository.findByUserId(userId);
        // Retrieve FixedEvents with start date before the period end time
        List<FixedEvent> fixedEvents = fixedEventRepository.findByUserIdAndStartDateTimeBefore(userId, periodEndTime);
        // Retrieve Timeboxes with start date before the period end time
        List<Timebox> timeboxes = timeboxRepository.findByUserIdAndStartDateTimeBefore(userId, periodEndTime);

        // Add TodoItems
        prompt.append("Table: todo_item\n");
        prompt.append("id,name,notes,category,priority,status,deadline,progress,required_time,user_id\n");
        for (TodoItem item : todoItems) {
            prompt.append(item.getId()).append(",")
                  .append(item.getName()).append(",")
                  .append(item.getNotes()).append(",")
                  .append(item.getCategory()).append(",")
                  .append(item.getPriority()).append(",")
                  .append(item.getStatus()).append(",")
                  .append(item.getDeadline()).append(",")
                  .append(item.getProgress()).append(",")
                  .append(item.getRequiredTime()).append(",")
                  .append(item.getUser().getId())
                  .append("\n");
        }
        prompt.append("\n");

        // Add Events
        prompt.append("\nTable: event\n");
        prompt.append("id,name,description,start_date_time,end_date_time,location,color,category,user_id\n");
        for (FixedEvent event : fixedEvents) {
            prompt.append(event.getId()).append(",")
                  .append(event.getName()).append(",")
                  .append(event.getDescription()).append(",")
                  .append(event.getStartDateTime()).append(",")
                  .append(event.getEndDateTime()).append(",")
                  .append(event.getLocation()).append(",")
                  .append(event.getColor()).append(",")
                  .append(event.getCategory()).append(",")
                  .append(event.getUser().getId())
                  .append("\n");
        }
        for (Timebox event : timeboxes) {
            prompt.append(event.getId()).append(",")
                  .append(event.getName()).append(",")
                  .append(event.getDescription()).append(",")
                  .append(event.getStartDateTime()).append(",")
                  .append(event.getEndDateTime()).append(",")
                  .append(event.getLocation()).append(",")
                  .append(event.getColor()).append(",")
                  .append(event.getCategory()).append(",")
                  .append(event.getUser().getId())
                  .append("\n");
        }
        prompt.append("\n");

        // Add FixedEvent
        prompt.append("\nTable: fixed_event\n");
        prompt.append("id,repeat_schedule\n");
        for (FixedEvent fixedEvent : fixedEvents) {
            prompt.append(fixedEvent.getId()).append(",")
                  .append(fixedEvent.getRepeatSchedule())
                  .append("\n");
        }
        prompt.append("\n");

        // Add Timebox
        prompt.append("\nTable: timebox");
        prompt.append("id,todo_id\n");
        for (Timebox timebox : timeboxes) {
            prompt.append(timebox.getId()).append(",")
                  .append(timebox.getTodoItem().getId())
                  .append("\n");
        }
        prompt.append("\n");
    }

    private static final String inheritanceExplanationPrompt = """
            From the following data use the columns: name, notes, category, priority, status, deadline, required_time:
            Table structure:
            •    todo_item: contains the to-do items.
            •    timebox: each timebox object references todo_item.id.
            •    event: each event references timebox.id.
            •    A todo_item can have multiple timeboxes.
            ·      IDs for new timeboxes must ALWAYS match the corresponding event.id (Foreign Key constraint). 
            ·      The timebox.id must be explicitly set to the same value as the event.id that was just created. 
            ·      Use currval(pg_get_serial_sequence('event', 'id')) to retrieve the last inserted event.id.
            IF Deleting is necessary, delete from timebox first before deleting from event.
            """;

    private static final String constraintsPrompt = """
            Scheduling Constraints
            Unary Constraints (Per Task) 
            1. Minimum task duration: 15 minutes per timebox 
            2. Maximum task duration: 5 hours (300minutes) per timebox per day for Work/University tasks 
            3. Daily Work/University limit: Cumulative time for Work/University tasks must not exceed 10 hours (600 minutes) per day 
            4. Time window: 
            Schedule between 8:00 AM and 8:00 PM, but can be extended for high-priority tasks with heavy workload)
            Consider the timeboxes in 15 minute intervals
            Schedule Work and University todos earlier in the day, other categories later a day.
            Only start with an event at the following minutes of an hour: 00,15,30,45
            5. Task filtering: Only schedule tasks where: 
            status != 'Done' 
            progress < 1.0 
            Deadline is within this week or next week (14 days) 
            6. Priority consideration: 
            High priority = most important; Medium priority = moderate importance; Low priority = lower importance. Generally consider high over medium over low priority to be done earlier.
            Don't overfill the schedule of one day with high-priority tasks.
            Urgency calculation: Earlier deadlines with lower progress should be prioritized, again respecting priority (urgent) 
            Schedule urgent tasks before less urgent tasks or less prioritized tasks (with respect to the time on each day)

            Binary Constraints (Between Tasks) 
            1. Very Important: No overlapping: timeboxes must NEVER overlap time-wise, neither with another timebox nor with an fixed_event 
            2. Break time: for two tasks directly one after another timewise if they are of equal category leave a break of 10 minutes, if not of same category leave 15 minutes
            Global Constraints 
            1. Schedule scope: Consider only the next 14 days including today
            2. Optimal distribution: Balance workload across available days 
            3. Prefer weekdays (Monday-Friday), if needed to meet deadlines use weekends.
            4. When creating the optimal schedule, try to insert all events. 
            5. If it is exceeding the available time, first drop items of lower priority to optimize the rest.
            6. Utilize the available time
            """;

    private static final String sqlTaskPrompt = """
            Just write the SQL script; no text, just a string containing the sql statement as a response. The string should be a Postgres SQL transaction starting with BEGIN at t and ending with COMMIT!
            """;
}
