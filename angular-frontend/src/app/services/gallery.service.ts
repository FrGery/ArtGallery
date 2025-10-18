import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {ArtworkListItem} from '../models/artwork-list-item.model';
import {CreateTechniqueCommand} from '../models/create-technique-command.model';
import {CreateArtworkCommand} from '../models/create-artwork-command.model';
import {TechniqueOptions} from '../models/technique-options.model';

const BASE_URL = 'http://localhost:8080/api/gallery';

@Injectable({
  providedIn: 'root'
})
export class GalleryService {

  constructor(private http: HttpClient) {
  }

  fetchArtworks(): Observable<ArtworkListItem[]> {
    return this.http.get<ArtworkListItem[]>(BASE_URL);
  }

  // gallery.service.ts
  createTechnique(command: CreateTechniqueCommand): Observable<void> {
    return this.http.post<void>('http://localhost:8080/api/gallery/techniques', command);
  }

  createArtwork(command: CreateArtworkCommand): Observable<void> {
    return this.http.post<void>('http://localhost:8080/api/gallery/artworks', command);
  }

  getTechniqueOptions(): Observable<TechniqueOptions[]> {
    return this.http.get<TechniqueOptions[]>('http://localhost:8080/api/gallery/techniques');
  }

}
