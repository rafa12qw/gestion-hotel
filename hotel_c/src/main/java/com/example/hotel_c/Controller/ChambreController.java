package com.example.hotel_c.Controller;

import com.example.hotel_c.Exception.ChambreNotFound;
import com.example.hotel_c.Model.Chambre;
import com.example.hotel_c.Repository.ChambreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ChambreController {
    @Autowired
    private ChambreRepository chambreRepository;
    private static final String uri = "hotel_c/api";

    @GetMapping(uri+"/chambres")
    public List<Chambre> getAllChambre() {
        return chambreRepository.findAll();
    }

    @PutMapping(uri+"/chambres/{id}")
    public Chambre updateChambre(@RequestBody Chambre nouvelleChambre, @PathVariable long id) throws ChambreNotFound {
        return chambreRepository.findById(id)
                .map(chambre -> {
                    chambre.setDernierDispo(nouvelleChambre.getDernierDispo());
                    chambre.setPrix(nouvelleChambre.getPrix());
                    chambre.setImgUrl(nouvelleChambre.getImgUrl());
                    chambre.setType(nouvelleChambre.getType());
                    return chambreRepository.save(chambre);
                }).orElseThrow(() -> new ChambreNotFound("Error : Chambre was not found"));
                
    }
}
