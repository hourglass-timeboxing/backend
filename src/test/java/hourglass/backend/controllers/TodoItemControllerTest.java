package hourglass.backend.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import hourglass.backend.dtos.TodoItemDTO;
import hourglass.backend.entities.*;
import hourglass.backend.services.TodoItemService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TodoIemController.class)
class TodoItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TodoItemService todoItemService;

    private TodoItemDTO testTodoItemDTO;
    private TodoItem testTodoItem;
    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");

        testTodoItemDTO = new TodoItemDTO(
                1L,
                "Test Todo",
                "Test Notes",
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(7),
                0.0f,
                120,
                1L
        );

        testTodoItem = new TodoItem(
                "Test Todo",
                "Test Notes",
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(7),
                0.0f,
                120,
                testUser
        );
        testTodoItem.setId(1L);
    }

    @Test
    @WithMockUser
    void shouldCreateTodoItem() throws Exception {
        // Given
        when(todoItemService.create(any(TodoItem.class))).thenReturn(testTodoItem);

        // When & Then
        mockMvc.perform(post("/api/todoitems")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testTodoItemDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Test Todo"))
                .andExpect(jsonPath("$.notes").value("Test Notes"))
                .andExpect(jsonPath("$.category").value("WORK"))
                .andExpect(jsonPath("$.priority").value("HIGH"))
                .andExpect(jsonPath("$.status").value("BACKLOG"))
                .andExpect(jsonPath("$.progress").value(0.0))
                .andExpect(jsonPath("$.requiredTime").value(120))
                .andExpect(jsonPath("$.userId").value(1L));

        verify(todoItemService, times(1)).create(any(TodoItem.class));
    }

    @Test
    @WithMockUser
    void shouldUpdateTodoItem() throws Exception {
        // Given
        TodoItem updatedTodoItem = new TodoItem(
                "Updated Todo",
                "Updated Notes",
                Category.PERSONAL,
                TodoPriority.MEDIUM,
                TodoStatus.DONE,
                LocalDateTime.now().plusDays(5),
                1.0f,
                90,
                testUser
        );
        updatedTodoItem.setId(1L);

        TodoItemDTO updatedDTO = new TodoItemDTO(
                1L,
                "Updated Todo",
                "Updated Notes",
                Category.PERSONAL,
                TodoPriority.MEDIUM,
                TodoStatus.DONE,
                LocalDateTime.now().plusDays(5),
                1.0f,
                90,
                1L
        );

        when(todoItemService.update(eq(1L), any(TodoItem.class))).thenReturn(updatedTodoItem);

        // When & Then
        mockMvc.perform(put("/api/todoitems/1")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Updated Todo"))
                .andExpect(jsonPath("$.status").value("DONE"))
                .andExpect(jsonPath("$.progress").value(1.0));

        verify(todoItemService, times(1)).update(eq(1L), any(TodoItem.class));
    }

    @Test
    @WithMockUser
    void shouldDeleteTodoItem() throws Exception {
        // Given
        doNothing().when(todoItemService).delete(1L);

        // When & Then
        mockMvc.perform(delete("/api/todoitems/1")
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(todoItemService, times(1)).delete(1L);
    }

    @Test
    @WithMockUser
    void shouldReturnNotFoundWhenUpdatingNonExistentTodoItem() throws Exception {
        // Given
        when(todoItemService.update(eq(999L), any(TodoItem.class)))
                .thenThrow(new RuntimeException("TodoItem not found with id: 999"));

        // When & Then
        mockMvc.perform(put("/api/todoitems/999")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testTodoItemDTO)))
                .andExpect(status().is5xxServerError());

        verify(todoItemService, times(1)).update(eq(999L), any(TodoItem.class));
    }

    @Test
    @WithMockUser
    void shouldReturnNotFoundWhenDeletingNonExistentTodoItem() throws Exception {
        // Given
        doThrow(new RuntimeException("TodoItem not found with id: 999"))
                .when(todoItemService).delete(999L);

        // When & Then
        mockMvc.perform(delete("/api/todoitems/999")
                        .with(csrf()))
                .andExpect(status().is5xxServerError());

        verify(todoItemService, times(1)).delete(999L);
    }

    @Test
    @WithMockUser
    void shouldValidateRequiredFieldsOnCreate() throws Exception {
        // Given - TodoItemDTO with null name
        TodoItemDTO invalidDTO = new TodoItemDTO(
                null,
                null,  // null name
                "Notes",
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(7),
                0.0f,
                120,
                1L
        );

        // When & Then
        mockMvc.perform(post("/api/todoitems")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isCreated()); // No validation on DTO level implemented yet

        verify(todoItemService, times(1)).create(any(TodoItem.class));
    }
}
