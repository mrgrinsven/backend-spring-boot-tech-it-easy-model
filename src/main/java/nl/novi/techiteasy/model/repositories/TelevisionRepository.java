package nl.novi.techiteasy.model.repositories;

import nl.novi.techiteasy.model.models.Television;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelevisionRepository extends JpaRepository<Television, Long> {
}
