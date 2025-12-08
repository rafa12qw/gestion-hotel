package com.example.gestion_hotel.controllers;

import com.example.gestion_hotel.Models.Hotel;
import com.example.gestion_hotel.client.model.Chambre;
import com.example.gestion_hotel.client.model.ChambreAPIClient;
import com.example.gestion_hotel.dto.HotelDto;
import com.example.gestion_hotel.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@RestController
public class HotelController {
    @Autowired
    HotelRepository hotelRepository;
    @Autowired
    ChambreAPIClient chambreAPIClient;

    private static final String uri = "agenceB/api/";

    @GetMapping(uri + "hotels")
    public List<HotelDto> getAllHotels(){
        List<Hotel> hotels = hotelRepository.findAll();
        List<HotelDto> hotelDtos = new ArrayList<>();
        for(Hotel hotel : hotels){
            String url = hotel.getApiUri() + "chambres";
            List<Chambre> chambres = chambreAPIClient.getChambres(url);
            chambres.forEach(c -> System.out.println(c.getImgUrl()));
            HotelDto hotelDto = new HotelDto(hotel.getId(),hotel.getNom(),hotel.getUbication(), hotel.getNbEtoiles(), hotel.getImgUrl());
            System.out.println(hotelDto.getImgUrl() + " image URL " + hotelDto.getNbEtoiles() +  " etoiles");
            hotelDto.setChambresDisponibles(chambres);
            hotelDtos.add(hotelDto);
        }
        return hotelDtos;
    }

    @GetMapping(uri+"offre/{idHotel}/{idChambre}")
    public Chambre getOffre(@PathVariable Long idHotel, @PathVariable Long idChambre){
        return hotelRepository.findById(idHotel)
                .get()
                .getChambresDisponibles()
                .stream()
                .filter(chambre -> Objects.equals(chambre.getId(), idChambre))
                .findFirst()
                .get();
    }

}
