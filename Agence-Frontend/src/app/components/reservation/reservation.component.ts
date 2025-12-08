import { Component, OnInit } from '@angular/core';
import { ReservationService } from '../../services/reservation.service';
import { Reservation } from '../../models/reservation.model';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-reservation',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './reservation.component.html',
  styleUrls: ['./reservation.component.css']
})
export class ReservationComponent implements OnInit {
  selected: any = null;
  nomClient = '';
  prenomClient = '';
  dateArrivee = '';
  dateDepart = '';
  message: string | null = null;
  reservationId: number | null = null;
  loading = false;
  submitted = false;
  error: string | null = null;

  constructor(private reservationService: ReservationService, public router: Router) {}

  ngOnInit(): void {
    this.reservationService.selected$.subscribe((s) => this.selected = s);
    if (!this.selected) {
      // no selection — return to list
      this.router.navigate(['/']);
    }
  }

  submit() {
    if (!this.selected) return;
    const res: Reservation = {
      nomClient: this.nomClient,
      prenomClient: this.prenomClient,
      dateArrivee: this.dateArrivee,
      dateDepart: this.dateDepart,
      chambreId: this.selected.chambre.id,
      hotel: this.selected.hotel
    } as Reservation;

    this.loading = true;
    this.error = null;
    this.reservationService.createReservation(res).subscribe({
      next: (resp) => {
        // backend may return the id directly or an object { id: ... }
        let id: number | null = null;
        if (typeof resp === 'number') id = resp;
        else if (resp && typeof resp === 'object') id = (resp as any).id ?? (resp as any).value ?? null;

        if (id) {
          this.reservationId = id;
          this.message = 'Réservation créée — confirmation id: ' + id;
          this.submitted = true;
        } else {
          this.message = 'Réservation créée';
          this.submitted = true;
        }
        this.loading = false;
      },
      error: (err) => {
        this.error = err?.error?.message || err.message || 'Erreur lors de la réservation';
        this.loading = false;
      }
    });
  }
}
