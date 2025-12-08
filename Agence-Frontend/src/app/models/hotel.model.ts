import { Chambre } from './chambre.model';

export interface Hotel {
  id?: number;
  nom: string;
  ubication?: string;
  nbEtoiles?: number;
  imgUrl?: string;
  apiUri?: string;
  chambresDisponibles?: Chambre[];
}
