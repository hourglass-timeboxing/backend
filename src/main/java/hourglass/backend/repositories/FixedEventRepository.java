package hourglass.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import hourglass.backend.entities.FixedEvent;

import java.util.List;

public interface FixedEventRepository extends JpaRepository<FixedEvent, Long>, JpaSpecificationExecutor<FixedEvent> {
    List<FixedEvent> findByUserId(Long userId);
}
