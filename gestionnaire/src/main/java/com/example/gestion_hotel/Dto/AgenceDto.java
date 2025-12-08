package com.example.gestion_hotel.Dto;

import com.example.gestion_hotel.client.Model.Hotel;

import java.util.ArrayList;
import java.util.List;

public class AgenceDto {
    private Long id;
    private String identifiant;
    private String nom;
    private  String password;
    private float pourcentage;
    private List<Hotel> hotelsPartenaires = new ArrayList<>();

    public AgenceDto(String identifiant, String nom, String password,  float pourcentage) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.password = password;
        this.pourcentage = pourcentage;
    }

    public Long getId() {
        return id;
    }

    public List<Hotel> getHotelsPartenaires() {
        return hotelsPartenaires;
    }


    public String getIdentifiant() {
        return identifiant;
    }

    public String getNom() {
        return nom;
    }

    public float getPourcentage() {
        return pourcentage;
    }

    public String getPassword() {
        return password;
    }

    public void setHotelsPartenaires(List<Hotel> hotelsPartenaires) {
        this.hotelsPartenaires = hotelsPartenaires;
    }
}

