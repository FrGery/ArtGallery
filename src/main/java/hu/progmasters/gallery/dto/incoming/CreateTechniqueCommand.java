package hu.progmasters.gallery.dto.incoming;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateTechniqueCommand {

    @NotBlank(message = "Technique name must not be blank")
    private String name;
}
