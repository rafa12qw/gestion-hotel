package com.example.gestion_hotel.Models;

import javax.persistence.*;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomClient;
    private String prenomClient;
    private String dateArrivee;
    private String dateDepart;
    private Long chambreId;
    private int nbPersonnes;
    private float prixTotal;

    // RELATION AVEC HOTEL
    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    // RELATION AVEC CLIENT
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;




    public Reservation() {}

    public Reservation(String nomClient,
                       String prenomClient,
                       String dateDebut,
                       String dateFin,
                       float prixTotal,
                       Hotel hotel,
                       Client client,
                       Long chambreId) {

        this.nomClient = nomClient;
        this.prenomClient = prenomClient;
        this.dateArrivee= dateDebut;
        this.dateDepart = dateFin;
        this.prixTotal = prixTotal;
        this.hotel = hotel;
        this.client = client;
        this.chambreId = chambreId;
    }

    public Long getId() {
        return id;
    }

    public int getNbPersonnes() {
        return nbPersonnes;
    }

    public String getDateArrivee() {
        return dateArrivee;
    }

    public Long getChambreId() {
        return chambreId;
    }

    public String getDateDepart() {
        return dateDepart;
    }

    public Hotel getHotel() {
        return hotel;
    }
}
