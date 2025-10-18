package hu.progmasters.gallery.dto.outgoing;

import hu.progmasters.gallery.domain.Technique;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TechniqueOptions {
    private Long id;
    private String name;

    public TechniqueOptions(Technique technique) {
        this.id = technique.getId();
        this.name = technique.getName();
    }
}
