package com.example.gestion_hotel.dto;

import com.example.gestion_hotel.client.model.Chambre;

import java.util.ArrayList;
import java.util.List;

public class HotelDto {
    private Long id;
    private String nom;
    private String ubication;
    private int nbEtoiles;
    private String imgUrl;

    private List<Chambre> chambresDisponibles;
    public HotelDto(){}
    public HotelDto(Long id, String nom, String ubication,  int nbEtoiles, String imgUrl) {
        this.id = id;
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

    public void setChambresDisponibles(List<Chambre> chambresDisponibles) {
        this.chambresDisponibles = chambresDisponibles;
    }

    public int getNbEtoiles() {
        return nbEtoiles;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void addChambre(Chambre chambre) {
        chambresDisponibles.add(chambre);
    }
}


