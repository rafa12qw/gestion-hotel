import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { HotelListComponent } from './components/hotel-list/hotel-list.component';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, HotelListComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'Trivago';
}
