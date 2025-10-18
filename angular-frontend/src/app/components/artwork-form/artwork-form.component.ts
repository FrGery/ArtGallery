import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { GalleryService } from '../../services/gallery.service';
import { Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import { TechniqueOptions } from '../../models/technique-options.model';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-artwork-form',
  standalone: false,
  templateUrl: './artwork-form.component.html',
  styleUrl: './artwork-form.component.css'
})
export class ArtworkFormComponent implements OnInit {
  artworkForm!: FormGroup;
  techniqueOptions: TechniqueOptions[] = [];

  constructor(
    private galleryService: GalleryService,
    private formBuilder: FormBuilder,
    private router: Router
  ) {}
  previewUrl: string = '';

  ngOnInit(): void {
    this.artworkForm = this.formBuilder.group({
      title: ['', [Validators.required, Validators.minLength(2)]],
      artist: ['', [Validators.required]],
      pictureUrl: ['', [Validators.required]],
      techniqueId: [null, Validators.required]
    });

    this.artworkForm.get('pictureUrl')?.valueChanges.subscribe(url => {
      this.previewUrl = url;
    });

    this.galleryService.getTechniqueOptions().subscribe({
      next: options => this.techniqueOptions = options
    });
  }

  onSubmit(): void {
    if (this.artworkForm.invalid) return;

    this.galleryService.createArtwork(this.artworkForm.value).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Success!',
          text: 'Artwork was created successfully.',
          confirmButtonText: 'OK'
        }).then(() => this.router.navigate(['gallery']));
      },
      error: (err: HttpErrorResponse) => {
        if (err.status === 400 && err.error?.fieldErrors) {
          for (let fieldError of err.error.fieldErrors) {
            const ctrl = this.artworkForm.get(fieldError.field);
            if (ctrl) ctrl.setErrors({ serverError: fieldError.message });
          }

        } else {
          Swal.fire({
            icon: 'error',
            title: 'Oops!',
            text: 'Something went wrong while saving the artwork.'
          });
        }
      },
      complete:()=> console.log('Artwork creation request completed'+ this.artworkForm.get.name)
    });
  }
}
