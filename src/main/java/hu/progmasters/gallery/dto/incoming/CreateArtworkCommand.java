package hu.progmasters.gallery.dto.incoming;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateArtworkCommand {
    private String title;
    private String artist;
    private Long techniqueId;

    @NotNull(message = "Image URL must not be null")
    private String pictureUrl;

}
