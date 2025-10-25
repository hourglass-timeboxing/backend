package hourglass.backend;

import com.fasterxml.jackson.databind.ObjectMapper;
import hourglass.backend.dtos.TodoItemDTO;
import hourglass.backend.entities.*;
import hourglass.backend.repositories.TodoItemRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class TodoItemIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TodoItemRepository todoItemRepository;

    @Autowired
    private EntityManager entityManager;

    private User testUser;

    @BeforeEach
    void setUp() {
        // Clear database
        todoItemRepository.deleteAll();

        // Create test user
        testUser = new User();
        testUser.setUsername("integrationTestUser");
        entityManager.persist(testUser);
        entityManager.flush();
    }

    @Test
    @WithMockUser
    void shouldPerformFullCRUDCycle() throws Exception {
        // CREATE
        TodoItemDTO createDTO = new TodoItemDTO(
                null,
                "Integration Test Todo",
                "Integration Test Notes",
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(7),
                0.0f,
                120,
                testUser.getId()
        );

        String createResponse = mockMvc.perform(post("/api/todoitems")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Integration Test Todo"))
                .andExpect(jsonPath("$.status").value("BACKLOG"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        TodoItemDTO createdDTO = objectMapper.readValue(createResponse, TodoItemDTO.class);
        Long todoItemId = createdDTO.getId();
        assertThat(todoItemId).isNotNull();

        // Verify in database
        TodoItem createdTodoItem = todoItemRepository.findById(todoItemId).orElseThrow();
        assertThat(createdTodoItem.getName()).isEqualTo("Integration Test Todo");
        assertThat(createdTodoItem.getStatus()).isEqualTo(TodoStatus.BACKLOG);

        // UPDATE
        TodoItemDTO updateDTO = new TodoItemDTO(
                todoItemId,
                "Updated Integration Todo",
                "Updated Notes",
                Category.PERSONAL,
                TodoPriority.MEDIUM,
                TodoStatus.DONE,
                LocalDateTime.now().plusDays(5),
                1.0f,
                90,
                testUser.getId()
        );

        mockMvc.perform(put("/api/todoitems/" + todoItemId)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Integration Todo"))
                .andExpect(jsonPath("$.status").value("DONE"))
                .andExpect(jsonPath("$.progress").value(1.0));

        // Verify update in database
        TodoItem updatedTodoItem = todoItemRepository.findById(todoItemId).orElseThrow();
        assertThat(updatedTodoItem.getName()).isEqualTo("Updated Integration Todo");
        assertThat(updatedTodoItem.getStatus()).isEqualTo(TodoStatus.DONE);
        assertThat(updatedTodoItem.getProgress()).isEqualTo(1.0f);

        // DELETE
        mockMvc.perform(delete("/api/todoitems/" + todoItemId)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        // Verify deletion in database
        assertThat(todoItemRepository.findById(todoItemId)).isEmpty();
    }

    @Test
    @WithMockUser
    void shouldCreateMultipleTodoItems() throws Exception {
        // Create first todo
        TodoItemDTO todo1 = new TodoItemDTO(
                null,
                "Todo 1",
                "Notes 1",
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(1),
                0.0f,
                60,
                testUser.getId()
        );

        mockMvc.perform(post("/api/todoitems")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(todo1)))
                .andExpect(status().isCreated());

        // Create second todo
        TodoItemDTO todo2 = new TodoItemDTO(
                null,
                "Todo 2",
                "Notes 2",
                Category.SPORTS,
                TodoPriority.LOW,
                TodoStatus.DONE,
                LocalDateTime.now().plusDays(2),
                1.0f,
                90,
                testUser.getId()
        );

        mockMvc.perform(post("/api/todoitems")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(todo2)))
                .andExpect(status().isCreated());

        // Verify both are in database
        assertThat(todoItemRepository.count()).isEqualTo(2);
    }

    @Test
    @WithMockUser
    void shouldHandleUpdateOfNonExistentTodoItem() throws Exception {
        TodoItemDTO updateDTO = new TodoItemDTO(
                999L,
                "Non-existent",
                "Notes",
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(7),
                0.0f,
                120,
                testUser.getId()
        );

        mockMvc.perform(put("/api/todoitems/999")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().is5xxServerError());
    }

    @Test
    @WithMockUser
    void shouldHandleDeleteOfNonExistentTodoItem() throws Exception {
        mockMvc.perform(delete("/api/todoitems/999")
                        .with(csrf()))
                .andExpect(status().is5xxServerError());
    }

    @Test
    @WithMockUser
    void shouldPersistAllTodoItemProperties() throws Exception {
        LocalDateTime deadline = LocalDateTime.of(2025, 12, 31, 23, 59);

        TodoItemDTO createDTO = new TodoItemDTO(
                null,
                "Detailed Todo",
                "Detailed Notes with special characters: äöü ß @#$%",
                Category.UNIVERSITY,
                TodoPriority.MEDIUM,
                TodoStatus.TIMEBOXED,
                deadline,
                0.75f,
                180,
                testUser.getId()
        );

        String response = mockMvc.perform(post("/api/todoitems")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        TodoItemDTO createdDTO = objectMapper.readValue(response, TodoItemDTO.class);

        // Verify all properties are correctly persisted
        TodoItem persistedTodoItem = todoItemRepository.findById(createdDTO.getId()).orElseThrow();
        assertThat(persistedTodoItem.getName()).isEqualTo("Detailed Todo");
        assertThat(persistedTodoItem.getNotes()).contains("äöü ß @#$%");
        assertThat(persistedTodoItem.getCategory()).isEqualTo(Category.UNIVERSITY);
        assertThat(persistedTodoItem.getPriority()).isEqualTo(TodoPriority.MEDIUM);
        assertThat(persistedTodoItem.getStatus()).isEqualTo(TodoStatus.TIMEBOXED);
        assertThat(persistedTodoItem.getProgress()).isEqualTo(0.75f);
        assertThat(persistedTodoItem.getRequiredTime()).isEqualTo(180);
        assertThat(persistedTodoItem.getUser().getId()).isEqualTo(testUser.getId());
    }
}
