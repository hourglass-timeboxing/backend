package hourglass.backend.repositories;

import hourglass.backend.entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class TodoItemRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private TodoItemRepository todoItemRepository;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setUsername("testuser");
        entityManager.persist(testUser);
        entityManager.flush();
    }

    @Test
    void shouldSaveTodoItem() {
        // Given
        TodoItem todoItem = new TodoItem(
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

        // When
        TodoItem savedTodoItem = todoItemRepository.save(todoItem);

        // Then
        assertThat(savedTodoItem.getId()).isNotNull();
        assertThat(savedTodoItem.getName()).isEqualTo("Test Todo");
        assertThat(savedTodoItem.getNotes()).isEqualTo("Test Notes");
        assertThat(savedTodoItem.getCategory()).isEqualTo(Category.WORK);
        assertThat(savedTodoItem.getPriority()).isEqualTo(TodoPriority.HIGH);
        assertThat(savedTodoItem.getStatus()).isEqualTo(TodoStatus.BACKLOG);
        assertThat(savedTodoItem.getProgress()).isEqualTo(0.0f);
        assertThat(savedTodoItem.getRequiredTime()).isEqualTo(120);
        assertThat(savedTodoItem.getUser()).isEqualTo(testUser);
    }

    @Test
    void shouldFindTodoItemById() {
        // Given
        TodoItem todoItem = new TodoItem(
                "Find Me",
                "Notes",
                Category.PERSONAL,
                TodoPriority.MEDIUM,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(3),
                0.5f,
                60,
                testUser
        );
        TodoItem savedTodoItem = entityManager.persist(todoItem);
        entityManager.flush();

        // When
        Optional<TodoItem> foundTodoItem = todoItemRepository.findById(savedTodoItem.getId());

        // Then
        assertThat(foundTodoItem).isPresent();
        assertThat(foundTodoItem.get().getName()).isEqualTo("Find Me");
    }

    @Test
    void shouldReturnEmptyWhenTodoItemNotFound() {
        // When
        Optional<TodoItem> foundTodoItem = todoItemRepository.findById(999L);

        // Then
        assertThat(foundTodoItem).isEmpty();
    }

    @Test
    void shouldFindAllTodoItems() {
        // Given
        TodoItem todoItem1 = new TodoItem(
                "Todo 1",
                "Notes 1",
                Category.WORK,
                TodoPriority.HIGH,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(1),
                0.0f,
                30,
                testUser
        );
        TodoItem todoItem2 = new TodoItem(
                "Todo 2",
                "Notes 2",
                Category.SPORTS,
                TodoPriority.LOW,
                TodoStatus.DONE,
                LocalDateTime.now().plusDays(2),
                1.0f,
                60,
                testUser
        );
        entityManager.persist(todoItem1);
        entityManager.persist(todoItem2);
        entityManager.flush();

        // When
        List<TodoItem> allTodoItems = todoItemRepository.findAll();

        // Then
        assertThat(allTodoItems).hasSize(2);
        assertThat(allTodoItems).extracting(TodoItem::getName).containsExactlyInAnyOrder("Todo 1", "Todo 2");
    }

    @Test
    void shouldUpdateTodoItem() {
        // Given
        TodoItem todoItem = new TodoItem(
                "Original Name",
                "Original Notes",
                Category.WORK,
                TodoPriority.LOW,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(5),
                0.0f,
                90,
                testUser
        );
        TodoItem savedTodoItem = entityManager.persist(todoItem);
        entityManager.flush();

        // When
        savedTodoItem.setName("Updated Name");
        savedTodoItem.setStatus(TodoStatus.DONE);
        savedTodoItem.setProgress(1.0f);
        TodoItem updatedTodoItem = todoItemRepository.save(savedTodoItem);

        // Then
        assertThat(updatedTodoItem.getName()).isEqualTo("Updated Name");
        assertThat(updatedTodoItem.getStatus()).isEqualTo(TodoStatus.DONE);
        assertThat(updatedTodoItem.getProgress()).isEqualTo(1.0f);
    }

    @Test
    void shouldDeleteTodoItem() {
        // Given
        TodoItem todoItem = new TodoItem(
                "Delete Me",
                "Notes",
                Category.PERSONAL,
                TodoPriority.MEDIUM,
                TodoStatus.BACKLOG,
                LocalDateTime.now().plusDays(4),
                0.0f,
                45,
                testUser
        );
        TodoItem savedTodoItem = entityManager.persist(todoItem);
        entityManager.flush();
        Long todoItemId = savedTodoItem.getId();

        // When
        todoItemRepository.deleteById(todoItemId);

        // Then
        Optional<TodoItem> deletedTodoItem = todoItemRepository.findById(todoItemId);
        assertThat(deletedTodoItem).isEmpty();
    }

    @Test
    void shouldCheckIfTodoItemExists() {
        // Given
        TodoItem todoItem = new TodoItem(
                "Exists",
                "Notes",
                Category.UNIVERSITY,
                TodoPriority.HIGH,
                TodoStatus.TIMEBOXED,
                LocalDateTime.now().plusDays(2),
                0.3f,
                120,
                testUser
        );
        TodoItem savedTodoItem = entityManager.persist(todoItem);
        entityManager.flush();

        // When & Then
        assertThat(todoItemRepository.existsById(savedTodoItem.getId())).isTrue();
        assertThat(todoItemRepository.existsById(999L)).isFalse();
    }
}
