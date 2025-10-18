package hu.progmasters.gallery.repository;

import hu.progmasters.gallery.domain.Artworks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtworksRepository extends JpaRepository<Artworks, Long> {
}
