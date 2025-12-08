package com.example.gestion_hotel.repository;


import com.example.gestion_hotel.Models.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long> {
    @Override
    Reservation getById(Long id);

    @Override
    List<Reservation> findAll();


}
