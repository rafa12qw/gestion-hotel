package com.example.gestion_hotel.data;

import com.example.gestion_hotel.Models.Client;
import com.example.gestion_hotel.Models.Hotel;
import com.example.gestion_hotel.repository.ClientRepository;
import com.example.gestion_hotel.repository.HotelRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class DatabaseInitializer {

    private Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);

    @Bean
    CommandLineRunner initDatabase(HotelRepository hotelRepository, ClientRepository clientRepository) {
        return args -> {

            Hotel hotelA = new Hotel(
                    "Hotel A – Grand Palace",
                    "12 Rue de la République, 75001 Paris, France",
                    "http://localhost:8090/hotel_a/api/",
                    5,
                    "http://localhost:8084/images/hotel_a.jpg"
            );

            Hotel hotelB = new Hotel(
                    "Hotel B – Soleil d'Or",
                    "88 Avenue Jean Jaurès, 69007 Lyon, France",
                    "http://localhost:8091/hotel_b/api/",
                    4,
                    "http://localhost:8084/images/hotel_b.jpeg"

            );

            Hotel hotelC = new Hotel(
                    "Hotel C – Bleu Marine",
                    "42 Boulevard du Littoral, 13007 Marseille, France",
                    "http://localhost:8092/hotel_c/api/",
                    3,
                    "http://localhost:8084/images/hotel_c.jpeg"

            );

            hotelRepository.save(hotelA);
            hotelRepository.save(hotelB);
            hotelRepository.save(hotelC);

            logger.info("Preloading hotels: " + hotelA.getNom());
            logger.info("Preloading hotels: " + hotelB.getNom());
            logger.info("Preloading hotels: " + hotelC.getNom());


            Client client = new Client("client", "Rafael","Chacon", "12345");
            clientRepository.save(client);
            logger.info("Preloading clients: " + client.getNom());

        };
    }



}