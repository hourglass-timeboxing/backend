package hourglass.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import hourglass.backend.entities.Timebox;

public interface TimeboxRepository extends JpaRepository<Timebox, Long>, JpaSpecificationExecutor<Timebox> {
}
