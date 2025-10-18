package hu.progmasters.gallery.repository;

import hu.progmasters.gallery.domain.Technique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface TechniqueRepository extends JpaRepository<Technique, Long> {
}
