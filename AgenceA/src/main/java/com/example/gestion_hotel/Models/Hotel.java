package com.example.gestion_hotel.Models;



import com.example.gestion_hotel.client.model.Chambre;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Hotel  {
    @Id
    @GeneratedValue()
    private Long id;
    private String nom;
    private String ubication;
    @Transient
    private List<Chambre> chambresDisponibles;
    private String apiUri;
    private int nbEtoiles;
    private String imgUrl;
    
    @OneToMany(mappedBy = "hotel")
    private List<Reservation> reservations = new ArrayList<>();

    public Hotel(){
    }
    public Hotel(String nom, String ubication, String apiUri, int nbEtoiles, String imgUrl) {
        this.nom = nom;
        this.ubication = ubication;
        this.chambresDisponibles = new ArrayList<>();
        this.apiUri = apiUri;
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
    public void addChambre(Chambre chambre) {
        chambresDisponibles.add(chambre);
    }

    public int getNbEtoiles() {
        return nbEtoiles;
    }

    public void setChambresDisponibles(List<Chambre> chambresDisponibles) {
        this.chambresDisponibles = chambresDisponibles;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public String getApiUri() {
        return apiUri;
    }
}
