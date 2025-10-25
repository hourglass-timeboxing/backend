package hourglass.backend.services;

import hourglass.backend.entities.FixedEvent;
import hourglass.backend.entities.Timebox;
import hourglass.backend.entities.TodoItem;
import hourglass.backend.entities.User;
import hourglass.backend.repositories.FixedEventRepository;
import hourglass.backend.repositories.TimeboxRepository;
import hourglass.backend.repositories.TodoItemRepository;
import hourglass.backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TodoItemRepository todoItemRepository;

    @Autowired
    private FixedEventRepository fixedEventRepository;

    @Autowired
    private TimeboxRepository timeboxRepository;

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
    }

    public User create(User user) {
        return userRepository.save(user);
    }

    public User update(Long id, User user) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        existingUser.setUsername(user.getUsername());

        return userRepository.save(existingUser);
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    public List<TodoItem> getTodoItemsByUserId(Long userId) {
        return todoItemRepository.findByUserId(userId);
    }

    public List<FixedEvent> getFixedEventsByUserId(Long userId) {
        return fixedEventRepository.findByUserId(userId);
    }

    public List<Timebox> getTimeboxesByUserId(Long userId) {
        return timeboxRepository.findByUserId(userId);
    }
}
