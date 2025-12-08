import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { Hotel } from '../models/hotel.model';
import { Chambre } from '../models/chambre.model';

@Injectable({ providedIn: 'root' })
export class ApiService {
  // AgenceA runs on port 8084 and exposes hotels at /agenceA/api/hotels
  private base = 'http://localhost:8084';

  constructor(private http: HttpClient) {}

  getHotels(): Observable<Hotel[]> {
    return this.http.get<Hotel[]>(`${this.base}/agenceA/api/hotels`);
  }

  // Helper to get a flat list of chambres from all hotels
  getAllChambres(): Observable<ChambreWithHotel[]> {
    return this.getHotels().pipe(
      map((hotels) => {
        const list: ChambreWithHotel[] = [];
        hotels.forEach((h) => {
          const chambres = h.chambresDisponibles || [];
          chambres.forEach((c) => list.push({ chambre: c, hotel: h }));
        });
        return list;
      })
    );
  }
}

export interface ChambreWithHotel {
  chambre: Chambre;
  hotel: Hotel;
}
