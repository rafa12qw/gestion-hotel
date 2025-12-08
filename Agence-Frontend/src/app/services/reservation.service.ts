import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Reservation } from '../models/reservation.model';
import { Observable, BehaviorSubject } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ReservationService {
  private base = 'http://localhost:8084';

  // holds the currently selected chambre+hotel when navigating to reservation
  private selectedSource = new BehaviorSubject<any>(null);
  selected$ = this.selectedSource.asObservable();

  constructor(private http: HttpClient) {}

  createReservation(reservation: Reservation): Observable<number> {
    return this.http.post<number>(`${this.base}/reservations/api/create`, reservation);
  }

  setSelected(payload: any) {
    this.selectedSource.next(payload);
  }
}
