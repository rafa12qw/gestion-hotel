package com.example.gestion_hotel.Controller;

import com.example.gestion_hotel.Dto.AgenceDto;
import com.example.gestion_hotel.Dto.FormDTO;
import com.example.gestion_hotel.Models.Agence;
import com.example.gestion_hotel.client.Model.Hotel;
import com.example.gestion_hotel.client.Model.HotelAPIClient;
import com.example.gestion_hotel.repository.AgenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.Normalizer;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


import static java.text.Normalizer.normalize;

@RestController

public class    AgenceController {
    @Autowired
    private AgenceRepository agenceRepository;

    @Autowired
    private HotelAPIClient hotelAPIClient;

    private static final String uri = "agence/api";
    private String normalize(String s) {
        if (s == null) return "";

        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .trim();
    }
    private String extractCity(String address) {
        if (address == null) return "";


        String[] parts = address.split(",");

        if (parts.length < 2) return normalize(address);


        String zone = parts[1].trim();


        return normalize(zone.replaceAll("\\d+", "").trim());
    }

    private LocalDate parse(String d) {
        return LocalDate.parse(d);
    }

    @GetMapping(uri + "/hotels")
    public List<AgenceDto> getAllHotels(@RequestParam String ville,
                                        @RequestParam String dateDebut,
                                        @RequestParam String dateFin,
                                        @RequestParam int nbPersonnes,
                                        @RequestParam int nbEtoilesMin){

        FormDTO form = new FormDTO();
        form.setVille(ville);
        form.setDateDebut(dateDebut);
        form.setDateFin(dateFin);
        form.setNbPersonnes(nbPersonnes);
        form.setNbEtoilesMin(nbEtoilesMin);

        List<Agence> agences = agenceRepository.findAll();
        List<AgenceDto> agenceDtos = new ArrayList<>();
        LocalDate debut = parse(form.getDateDebut());
        for (Agence agence : agences) {

            List<Hotel> hotelsPartenaires = hotelAPIClient.getHotels(agence.getUri() + "hotels");
            System.out.println(hotelsPartenaires);
            List<Hotel> hotelsFiltres = hotelsPartenaires.stream()
                    .filter(h -> extractCity(h.getUbication()).equals(normalize(form.getVille())))
                    .filter(h -> h.getNbEtoiles() >= form.getNbEtoilesMin())
                    
                    .filter(h -> h.getChambresDisponibles().stream()
                            .anyMatch(c ->
                                    c.getNbPersonnes() >= form.getNbPersonnes() &&
                                            parse(c.getDernierDispo()).isBefore(debut.plusDays(1)) // <=
                            )
                    )

                    .collect(Collectors.toList());
            
            hotelsFiltres.forEach(h -> System.out.println(h.getImgUrl()));


            AgenceDto dto = new AgenceDto(
                    agence.getNom(),
                    agence.getIdentifiant(),
                    agence.getPassword(),
                    agence.getPourcentage()
            );
            dto.setHotelsPartenaires(hotelsFiltres);

            agenceDtos.add(dto);
        }

        return agenceDtos;
    }



}
