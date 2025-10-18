package hu.progmasters.gallery.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "artworks")
@NoArgsConstructor
@AllArgsConstructor
public class Artworks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "artist")
    private String Artist;

    @Column(name = "title")
    private String title;

    @Column(name = "picture_Url", columnDefinition = "TEXT")
    private String pictureUrl;

    @ManyToOne
    @JoinColumn(name = "technique_id")
    private Technique technique;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
