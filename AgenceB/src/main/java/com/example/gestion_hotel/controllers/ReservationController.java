package com.example.gestion_hotel.controllers;

import com.example.gestion_hotel.Models.Reservation;
import com.example.gestion_hotel.client.model.Chambre;
import com.example.gestion_hotel.client.model.ChambreAPIClient;
import com.example.gestion_hotel.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class ReservationController {
    @Autowired
    ReservationRepository reservationRepository;
    @Autowired
    ChambreAPIClient chambreAPIClient;
    private final String uri = "/reservations/api";

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(uri + "/create")
    public Long createReservation(@RequestBody Reservation reservation){
        Chambre chambre = reservation.getHotel()
                .getChambresDisponibles()
                .stream()
                .filter( c -> Objects.equals(c.getId(), reservation.getChambreId()))
                .findFirst()
                .orElse(null);
        assert chambre != null;
        chambre.setDernierDispo(reservation.getDateDepart());
        chambreAPIClient.updateChambre(
                reservation.getHotel().getApiUri() + "/chambres/" + chambre.getId(),
                chambre);
        return reservationRepository.save(reservation).getId();
    }
}
