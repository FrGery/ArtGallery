import {Component, OnInit} from '@angular/core';
import {ArtworkListItem} from '../../models/artwork-list-item.model';
import {GalleryService} from '../../services/gallery.service';

@Component({
  selector: 'app-artwork-list',
  standalone: false,
  templateUrl: './artwork-list.component.html',
  styleUrl: './artwork-list.component.css'
})
export class ArtworkListComponent implements OnInit {
  artworks: ArtworkListItem[] = [];

  constructor(private galleryService: GalleryService) {
  }

  ngOnInit(): void {
    this.loadArtwork();
  }

  private loadArtwork() {
    this.galleryService.fetchArtworks().subscribe({
      next: value => this.artworks = value,
      error: err => console.error(err),
      complete: () =>
        console.log(this.artworks ? 'Artworks loaded successfully' : 'No artworks found')
    })
  }
}

