package hu.progmasters.gallery.service;

import hu.progmasters.gallery.domain.Technique;
import hu.progmasters.gallery.dto.incoming.CreateTechniqueCommand;
import hu.progmasters.gallery.dto.outgoing.TechniqueOptions;
import hu.progmasters.gallery.repository.TechniqueRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TechniqueService {

    private final TechniqueRepository techniqueRepository;

    public TechniqueService(TechniqueRepository techniqueRepository) {
        this.techniqueRepository = techniqueRepository;
    }

    public void addTechnique(CreateTechniqueCommand command) {
        Technique technique = new Technique();
        technique.setName(command.getName());
        techniqueRepository.save(technique);
    }

    public List<TechniqueOptions> getAllTechniqueOptions() {
        return techniqueRepository.findAll()
                .stream()
                .map(t -> new TechniqueOptions(t.getId(), t.getName()))
                .collect(Collectors.toList());
    }
}
