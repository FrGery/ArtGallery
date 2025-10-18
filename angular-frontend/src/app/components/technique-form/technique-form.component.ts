import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { GalleryService } from '../../services/gallery.service';
import { Router } from '@angular/router';
import { HttpErrorResponse } from '@angular/common/http';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-technique-form',
  standalone: false,
  templateUrl: './technique-form.component.html',
  styleUrls: ['./technique-form.component.css'] // ✅ FIXED
})
export class TechniqueFormComponent implements OnInit {
  techniqueForm!: FormGroup;

  constructor(
    private galleryService: GalleryService,
    private formBuilder: FormBuilder,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.techniqueForm = this.formBuilder.group({
      name: ['', [Validators.required, Validators.minLength(2)]]
    });
  }

  onSubmit(): void {
    this.galleryService.createTechnique(this.techniqueForm.value).subscribe({
      next: () => {

        console.log('Technique created:', this.techniqueForm.value);

        Swal.fire({
          icon: 'success',
          title: 'Technique Created',
          text: 'The new technique has been successfully saved.',

        }).then(() => {
          this.router.navigate(['/gallery']);
        });
      },
      error: (err) => {
        if (err instanceof HttpErrorResponse && err.status === 400) {
          for (let fieldError of err.error.fieldErrors || []) {
            const formControl = this.techniqueForm.get(fieldError.field);
            if (formControl) {
              formControl.setErrors({ serverError: fieldError.message });
            }
          }
        } else {
          Swal.fire({
            icon: 'error',
            title: 'Oops!',
            text: 'This technique is already registered.',
          });
        }
      }
    });
  }
}
