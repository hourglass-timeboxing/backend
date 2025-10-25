package hourglass.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import hourglass.backend.entities.Timebox;

import java.util.List;

public interface TimeboxRepository extends JpaRepository<Timebox, Long>, JpaSpecificationExecutor<Timebox> {
    List<Timebox> findByUserId(Long userId);
    List<Timebox> findByTodoItemId(Long todoItemId);
}
