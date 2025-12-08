package com.example.gestion_hotel.repository;

import com.example.gestion_hotel.Models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    public Optional<Client> findByIdentifiant(String identifiant);

}
