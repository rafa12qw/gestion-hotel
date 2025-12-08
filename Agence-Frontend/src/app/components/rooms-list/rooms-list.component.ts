import { Component, OnInit } from '@angular/core';
import { ApiService, ChambreWithHotel } from '../../services/api.service';
import { ReservationService } from '../../services/reservation.service';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-rooms-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './rooms-list.component.html',
  styleUrls: ['./rooms-list.component.css']
})
export class RoomsListComponent implements OnInit {
  chambres: ChambreWithHotel[] = [];
  loading = false;
  error: string | null = null;

  constructor(private api: ApiService, private reservation: ReservationService, private router: Router) {}

  ngOnInit(): void {
    this.loading = true;
    this.api.getAllChambres().subscribe({
      next: (list) => {
        this.chambres = list;
        this.loading = false;
      },
      error: (err) => {
        this.error = err.message || 'Failed to load chambres';
        this.loading = false;
      }
    });
  }

  reserve(item: ChambreWithHotel) {
    // store selected and navigate to reservation page
    this.reservation.setSelected(item);
    this.router.navigate(['/reservation']);
  }
}
