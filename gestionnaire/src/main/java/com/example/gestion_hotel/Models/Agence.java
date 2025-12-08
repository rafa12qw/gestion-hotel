package com.example.gestion_hotel.Models;

import com.example.gestion_hotel.client.Model.Hotel;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Agence {
    @Id
    @GeneratedValue
    private Long id;
    private String identifiant;
    private String nom;
    private  String password;
    private float pourcentage;
   @Transient
    private List<Hotel> hotelsPartenaires = new ArrayList<>();
    private String uri;
    public Agence(){

    }
    public Agence(String identifiant, String nom, String password,  float pourcentage, String uri) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.password = password;
        this.pourcentage = pourcentage;
        this.uri = uri;
    }

    public Long getId() {
        return id;
    }

    public List<Hotel> getHotelsPartenaires() {
        return hotelsPartenaires;
    }

    public String getUri() {
        return uri;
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
