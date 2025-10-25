package hourglass.backend.services;

import hourglass.backend.entities.*;
import hourglass.backend.repositories.TodoItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoItemServiceTest {

    @Mock
    private TodoItemRepository todoItemRepository;

    @InjectMocks
    private TodoItemService todoItemService;

    private User testUser;
    private TodoItem testTodoItem;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");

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
    void shouldCreateTodoItem() {
        // Given
        when(todoItemRepository.save(any(TodoItem.class))).thenReturn(testTodoItem);

        // When
        TodoItem createdTodoItem = todoItemService.create(testTodoItem);

        // Then
        assertThat(createdTodoItem).isNotNull();
        assertThat(createdTodoItem.getId()).isEqualTo(1L);
        assertThat(createdTodoItem.getName()).isEqualTo("Test Todo");
        verify(todoItemRepository, times(1)).save(testTodoItem);
    }

    @Test
    void shouldUpdateExistingTodoItem() {
        // Given
        TodoItem updatedData = new TodoItem(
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

        when(todoItemRepository.findById(1L)).thenReturn(Optional.of(testTodoItem));
        when(todoItemRepository.save(any(TodoItem.class))).thenReturn(testTodoItem);

        // When
        TodoItem updatedTodoItem = todoItemService.update(1L, updatedData);

        // Then
        assertThat(updatedTodoItem).isNotNull();
        verify(todoItemRepository, times(1)).findById(1L);
        verify(todoItemRepository, times(1)).save(testTodoItem);

        assertThat(testTodoItem.getName()).isEqualTo("Updated Todo");
        assertThat(testTodoItem.getNotes()).isEqualTo("Updated Notes");
        assertThat(testTodoItem.getCategory()).isEqualTo(Category.PERSONAL);
        assertThat(testTodoItem.getPriority()).isEqualTo(TodoPriority.MEDIUM);
        assertThat(testTodoItem.getStatus()).isEqualTo(TodoStatus.DONE);
        assertThat(testTodoItem.getProgress()).isEqualTo(1.0f);
        assertThat(testTodoItem.getRequiredTime()).isEqualTo(90);
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentTodoItem() {
        // Given
        when(todoItemRepository.findById(anyLong())).thenReturn(Optional.empty());

        TodoItem updatedData = new TodoItem(
                "Updated Todo",
                "Updated Notes",
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(7),
                0.0f,
                120,
                testUser
        );

        // When & Then
        assertThatThrownBy(() -> todoItemService.update(999L, updatedData))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("TodoItem not found with id: 999");

        verify(todoItemRepository, times(1)).findById(999L);
        verify(todoItemRepository, never()).save(any(TodoItem.class));
    }

    @Test
    void shouldDeleteExistingTodoItem() {
        // Given
        when(todoItemRepository.existsById(1L)).thenReturn(true);
        doNothing().when(todoItemRepository).deleteById(1L);

        // When
        todoItemService.delete(1L);

        // Then
        verify(todoItemRepository, times(1)).existsById(1L);
        verify(todoItemRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentTodoItem() {
        // Given
        when(todoItemRepository.existsById(anyLong())).thenReturn(false);

        // When & Then
        assertThatThrownBy(() -> todoItemService.delete(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("TodoItem not found with id: 999");

        verify(todoItemRepository, times(1)).existsById(999L);
        verify(todoItemRepository, never()).deleteById(anyLong());
    }

    @Test
    void shouldHandleNullValuesInUpdate() {
        // Given
        TodoItem updatedData = new TodoItem(
                "Updated Todo",
                null,
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(7),
                0.0f,
                120,
                testUser
        );

        when(todoItemRepository.findById(1L)).thenReturn(Optional.of(testTodoItem));
        when(todoItemRepository.save(any(TodoItem.class))).thenReturn(testTodoItem);

        // When
        TodoItem updatedTodoItem = todoItemService.update(1L, updatedData);

        // Then
        assertThat(updatedTodoItem.getNotes()).isNull();
        verify(todoItemRepository, times(1)).save(testTodoItem);
    }
}
