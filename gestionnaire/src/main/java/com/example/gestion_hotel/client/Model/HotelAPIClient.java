package com.example.gestion_hotel.client.Model;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class HotelAPIClient {
    private final RestTemplate restTemplate;

    public HotelAPIClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Hotel> getHotels(String uri){
        ResponseEntity<Hotel[]> response = restTemplate.getForEntity(uri, Hotel[].class);
        return response.getBody() != null ? Arrays.asList(response.getBody()) : new ArrayList<>();
    }
}
