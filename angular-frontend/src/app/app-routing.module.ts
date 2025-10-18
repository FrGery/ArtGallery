import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import {ArtworkListComponent} from './components/artwork-list/artwork-list.component';
import {ArtworkFormComponent} from './components/artwork-form/artwork-form.component';
import {TechniqueFormComponent} from './components/technique-form/technique-form.component';

const routes: Routes = [
  {path:'', component: ArtworkListComponent},
  {path:'gallery', component: ArtworkListComponent},
  {path:'artwork-form', component: ArtworkFormComponent},
  {path:'technique-form', component: TechniqueFormComponent},
  {path:'**', redirectTo: '/gallery'},
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
