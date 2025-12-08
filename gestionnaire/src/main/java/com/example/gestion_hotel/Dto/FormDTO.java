package com.example.gestion_hotel.Dto;

public class FormDTO {

    private String ville;
    private String dateDebut;
    private String dateFin;
    private int nbPersonnes;
    private int nbEtoilesMin;

    public FormDTO() {
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(String dateDebut) {
        this.dateDebut = dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public void setDateFin(String dateFin) {
        this.dateFin = dateFin;
    }

    public int getNbPersonnes() {
        return nbPersonnes;
    }

    public void setNbPersonnes(int nbPersonnes) {
        this.nbPersonnes = nbPersonnes;
    }

    public int getNbEtoilesMin() {
        return nbEtoilesMin;
    }

    public void setNbEtoilesMin(int nbEtoilesMin) {
        this.nbEtoilesMin = nbEtoilesMin;
    }
}
