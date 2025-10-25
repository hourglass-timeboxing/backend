package hourglass.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import hourglass.backend.entities.FixedEvent;

public interface FixedEventRepository extends JpaRepository<FixedEvent, Long>, JpaSpecificationExecutor<FixedEvent> {
}
