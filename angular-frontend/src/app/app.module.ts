import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { ArtworkListComponent } from './components/artwork-list/artwork-list.component';
import { NavbarComponent } from './components/navbar/navbar.component';
import { ArtworkFormComponent } from './components/artwork-form/artwork-form.component';
import { TechniqueFormComponent } from './components/technique-form/technique-form.component';
import {HttpClientModule} from '@angular/common/http';
import {ReactiveFormsModule} from '@angular/forms';

@NgModule({
  declarations: [
    AppComponent,
    ArtworkListComponent,
    NavbarComponent,
    ArtworkFormComponent,
    TechniqueFormComponent

  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    ReactiveFormsModule

  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
