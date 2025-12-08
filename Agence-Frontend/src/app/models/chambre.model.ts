export interface Chambre {
  id?: number;
  type: string;
  prix: number;
  dernierDispo?: string;
  imgUrl?: string;
  nbPersonnes: number;
}
