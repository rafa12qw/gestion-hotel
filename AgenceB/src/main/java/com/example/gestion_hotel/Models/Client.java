package com.example.gestion_hotel.Models;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Client {
    @Id
    @GeneratedValue
    private Long id;
    private String identifiant;
    private String nom;
    private String prenom;
    private  String password;

    @OneToMany(mappedBy = "client")
    private List<Reservation> reservations = new ArrayList<>();
    public Client(){

    }
    public Client(String identifiant, String nom, String prenom, String password) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.prenom = prenom;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public String getPrenom() {
        return prenom;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public String getNom() {
        return nom;
    }

    public String getPassword() {
        return password;
    }
}
