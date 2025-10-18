package hu.progmasters.gallery.dto.outgoing;

import hu.progmasters.gallery.domain.Artworks;
import lombok.Data;

@Data

public class ArtworkFormItem {

    private String title;
    private String artist;
    private String pictureUrl;
    private Long techniqueId;

    public ArtworkFormItem(Artworks artworks) {
        this.title = artworks.getTitle();
        this.artist = artworks.getArtist();
        this.pictureUrl = artworks.getPictureUrl();
        this.techniqueId = artworks.getTechnique().getId();
    }
}
