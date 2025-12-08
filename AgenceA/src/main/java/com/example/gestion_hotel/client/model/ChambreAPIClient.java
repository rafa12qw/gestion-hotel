package com.example.gestion_hotel.client.model;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ChambreAPIClient {
    private final RestTemplate restTemplate;
    
    public ChambreAPIClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Chambre> getChambres(String url) {
        ResponseEntity<Chambre[]> response = restTemplate.getForEntity(url, Chambre[].class);
        return response.getBody() != null ? Arrays.asList(response.getBody()) : new ArrayList<>();
    }

    public void updateChambre(String uri, Chambre chambre){
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Chambre> requestEntity = new HttpEntity<>(chambre, headers);

        restTemplate.exchange(uri, HttpMethod.PUT, requestEntity, Void.class);
    }
}
