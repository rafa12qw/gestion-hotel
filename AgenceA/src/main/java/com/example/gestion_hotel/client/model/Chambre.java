package com.example.gestion_hotel.client.model;


public class    Chambre {
    private Long id;
    private String type;
    private float prix;
    private String dernierDispo;
    private String imgUrl;
    private int nbPersonnes;
    public Chambre(){}
    public Chambre(String type, float prix, String dernierDispo,String imgUrl,  int nbPersonnes ) {
        this.type = type;
        this.prix = prix;
        this.dernierDispo = dernierDispo;
        this.imgUrl = imgUrl;
        this.nbPersonnes = nbPersonnes;
    }

    public Long getId() {
        return id;
    }
    public float getPrix() {
        return prix;
    }

    public String getType() {
        return type;
    }

    public float getAdjustedPrix(float pourcentage){
        return prix * pourcentage;
    }

    public String getDernierDispo() {
        return dernierDispo;
    }

    public int getNbPersonnes() {
        return nbPersonnes;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setDernierDispo(String dernierDispo) {
        this.dernierDispo = dernierDispo;
    }

}
