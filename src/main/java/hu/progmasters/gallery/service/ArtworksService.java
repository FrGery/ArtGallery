package hu.progmasters.gallery.service;

import hu.progmasters.gallery.domain.Artworks;
import hu.progmasters.gallery.domain.Technique;
import hu.progmasters.gallery.dto.incoming.CreateArtworkCommand;
import hu.progmasters.gallery.dto.outgoing.ArtworkListItem;
import hu.progmasters.gallery.repository.ArtworksRepository;
import hu.progmasters.gallery.repository.TechniqueRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ArtworksService {

    private  final ArtworksRepository artworksRepository;
    private final TechniqueRepository techniqueRepository;

    @Autowired
    public ArtworksService(ArtworksRepository artworksRepository, TechniqueRepository techniqueRepository) {
        this.artworksRepository = artworksRepository;
        this.techniqueRepository = techniqueRepository;
    }

    public List<ArtworkListItem> fetchAllArtworks() {
        return artworksRepository.findAll().stream()
                .map(ArtworkListItem::new)
                .toList();
    }

    public void createArtwork(CreateArtworkCommand command) {
        Artworks artwork = mapCreateArtworkCommandToEntity(command);
        artworksRepository.save(artwork);
    }

    private Artworks mapCreateArtworkCommandToEntity(CreateArtworkCommand command) {
        Technique technique = techniqueRepository.findById(command.getTechniqueId())
                .orElseThrow(() -> new IllegalArgumentException("Technique not found"));

        Artworks artwork = new Artworks();
        artwork.setTitle(command.getTitle());
        artwork.setArtist(command.getArtist());
        artwork.setPictureUrl(command.getPictureUrl());
        artwork.setTechnique(technique);

        return artwork;
    }
}
