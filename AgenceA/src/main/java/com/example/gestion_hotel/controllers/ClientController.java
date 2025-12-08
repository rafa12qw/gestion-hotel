package com.example.gestion_hotel.controllers;

import com.example.gestion_hotel.Models.Client;
import com.example.gestion_hotel.exceptions.ClientIncorrectPasswordException;
import com.example.gestion_hotel.exceptions.ClientNotFoundException;
import com.example.gestion_hotel.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class ClientController {
    @Autowired
    private ClientRepository clientRepository;
    private static final String uri = "clients/api/";

    @GetMapping(uri + "/login")
    public Client login(@RequestParam String identifiant, @RequestParam String password)
            throws ClientNotFoundException, ClientIncorrectPasswordException {

        Optional<Client> clientOpt = clientRepository.findByIdentifiant(identifiant);

        if (!clientOpt.isPresent()) {
            throw new ClientNotFoundException("Error : Client not found");
        }

        Client client = clientOpt.get();

        if (!client.getPassword().equals(password)) {
            throw new ClientIncorrectPasswordException("Error : Incorrect password");
        }

        return client;
    }
}