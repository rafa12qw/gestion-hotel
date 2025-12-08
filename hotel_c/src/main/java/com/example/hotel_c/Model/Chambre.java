package com.example.hotel_c.Model;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Chambre {
    @Id
    @GeneratedValue
    private Long id;
    private String type;
    private float prix;
    private String dernierDispo;
    private String imgUrl;
    private int nbPersonnes;
    
    

    public Chambre() {}
    public Chambre(Long id, String type, float prix, String dernierDispo, String imgUrl, int nbPersonnes ) {
        this.id = id;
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

    public String getImgUrl() {
        return imgUrl;
    }

    public String getDernierDispo() {
        return dernierDispo;
    }

    public void setDernierDispo(String dernierDispo) {
        this.dernierDispo = dernierDispo;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public int getNbPersonnes() {
        return nbPersonnes;
    }
}
