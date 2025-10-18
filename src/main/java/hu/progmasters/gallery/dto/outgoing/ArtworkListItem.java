package hu.progmasters.gallery.dto.outgoing;

import com.fasterxml.jackson.annotation.JsonFormat;
import hu.progmasters.gallery.domain.Artworks;
import lombok.Data;

import java.time.LocalDateTime;

@Data

public class ArtworkListItem {
    private long id;
    private String title;
    private String artist;
    private String pictureUrl;
    private String techniqueName;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    public ArtworkListItem(Artworks artworks) {
        this.id = artworks.getId();
        this.title = artworks.getTitle();
        this.artist = artworks.getArtist();
        this.pictureUrl = artworks.getPictureUrl();
        this.techniqueName = artworks.getTechnique().getName();
        this.createdAt = artworks.getCreatedAt();
    }
}

