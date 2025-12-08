import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs/internal/Observable';


export interface Chambre {
   id: number;
   type: string;
   prix: number;
   dernierDispo: string;
   nbPersonnes: number;
}
export interface Hotel {
  id: number;
  nom: string;
  ubication: string;
  nbEtoiles: number;
  chambresDisponibles: Chambre[];
  imgUrl: string;
}

export interface AgenceDto {
  nom: string;
  identifiant: string;
  password: string;
  pourcentage: number;
  hotelsPartenaires: Hotel[];
}

@Injectable({
  providedIn: 'root'
})
export class AgencesService {
  private agencesUrl = 'http://localhost:8080/agence/api/hotels';

  constructor(private http: HttpClient) { }

  getHotels(
    ville: string,
    dateDebut: string,
    dateFin: string,
    nbPersonnes: number,
    nbEtoilesMin: number
  ): Observable<AgenceDto[]>{
    const params = new HttpParams()
      .set('ville', ville)
      .set('dateDebut', dateDebut)
      .set('dateFin', dateFin)
      .set('nbPersonnes', nbPersonnes.toString())
      .set('nbEtoilesMin', nbEtoilesMin.toString());
    
      return this.http.get<AgenceDto[]>(this.agencesUrl, { params });
  }
}
