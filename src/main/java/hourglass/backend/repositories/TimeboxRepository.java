package hourglass.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import hourglass.backend.entities.Timebox;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeboxRepository extends JpaRepository<Timebox, Long>, JpaSpecificationExecutor<Timebox> {
    List<Timebox> findByUserId(Long userId);
    List<Timebox> findByTodoItemId(Long todoItemId);

    @Query("SELECT t FROM Timebox t WHERE t.user.id = :userId AND t.startDateTime < :endDateTime")
    List<Timebox> findByUserIdAndStartDateTimeBefore(@Param("userId") Long userId, @Param("endDateTime") LocalDateTime endDateTime);
}
