package hourglass.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import hourglass.backend.entities.FixedEvent;

import java.time.LocalDateTime;
import java.util.List;

public interface FixedEventRepository extends JpaRepository<FixedEvent, Long>, JpaSpecificationExecutor<FixedEvent> {
    List<FixedEvent> findByUserId(Long userId);

    @Query("SELECT f FROM FixedEvent f WHERE f.user.id = :userId AND f.startDateTime < :endDateTime")
    List<FixedEvent> findByUserIdAndStartDateTimeBefore(@Param("userId") Long userId, @Param("endDateTime") LocalDateTime endDateTime);
}
