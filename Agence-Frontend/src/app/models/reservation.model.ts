import { Hotel } from './hotel.model';
import { Client } from './client.model';

export interface Reservation {
  id?: number;
  nomClient: string;
  prenomClient: string;
  dateArrivee: string;
  dateDepart: string;
  chambreId: number;
  nbPersonnes?: number;
  prixTotal?: number;
  hotel: Hotel;
  client?: Client;
}
