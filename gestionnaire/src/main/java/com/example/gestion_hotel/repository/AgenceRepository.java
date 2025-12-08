package com.example.gestion_hotel.repository;

import com.example.gestion_hotel.Models.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    public Agence findByIdentifiant(String identifiant);

}
