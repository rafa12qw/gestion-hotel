package com.example.gestion_hotel.client.Model;



import java.util.ArrayList;
import java.util.List;

public class Hotel  {
    private Long id;
    private String nom;
    private String ubication;
    private int nbEtoiles;
    private List<Chambre> chambresDisponibles;
    private String imgUrl;



    public Hotel(){
    }
    public Hotel(Long id, String nom, String ubication, String apiUri, int nbEtoiles, String imgUrl) {
        this.nom = nom;
        this.ubication = ubication;
        this.chambresDisponibles = new ArrayList<>();
        this.nbEtoiles = nbEtoiles;
        this.imgUrl = imgUrl;
    }
    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public List<Chambre> getChambresDisponibles() {
        return chambresDisponibles;
    }

    public String getUbication() {
        return ubication;
    }

    public int getNbEtoiles() {
        return nbEtoiles;
    }

    public void addChambre(Chambre chambre) {
        chambresDisponibles.add(chambre);
    }

    public String getImgUrl() {
        return imgUrl;
    }
}
