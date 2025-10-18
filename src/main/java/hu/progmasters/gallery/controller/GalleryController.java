package hu.progmasters.gallery.controller;

import hu.progmasters.gallery.dto.incoming.CreateArtworkCommand;
import hu.progmasters.gallery.dto.incoming.CreateTechniqueCommand;
import hu.progmasters.gallery.dto.outgoing.ArtworkListItem;
import hu.progmasters.gallery.dto.outgoing.TechniqueOptions;
import hu.progmasters.gallery.service.ArtworksService;
import hu.progmasters.gallery.service.TechniqueService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@Slf4j
public class GalleryController {

    private final ArtworksService artworksService;
    private final TechniqueService techniqueService;

    @Autowired
    public GalleryController(ArtworksService artworksService, TechniqueService techniqueService) {
        this.artworksService = artworksService;
        this.techniqueService = techniqueService;
    }

    @GetMapping
    public ResponseEntity<List<ArtworkListItem>> getAllArtworks() {
        log.info("Fetching all artworks");
        return new ResponseEntity<>(artworksService.fetchAllArtworks(), HttpStatus.OK);
    }

    @PostMapping("/techniques")
    public ResponseEntity<Void> addTechnique(@RequestBody @Valid CreateTechniqueCommand command) {
        techniqueService.addTechnique(command);
        log.info("Adding a new technique");
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/artworks")
    public ResponseEntity<Void> createArtwork(@Valid @RequestBody CreateArtworkCommand command) {
        log.info("Creating a new artwork: {}", command);
        artworksService.createArtwork(command);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/techniques")
    public List<TechniqueOptions> getAllTechniqueOptions() {
        return techniqueService.getAllTechniqueOptions();
    }
}



