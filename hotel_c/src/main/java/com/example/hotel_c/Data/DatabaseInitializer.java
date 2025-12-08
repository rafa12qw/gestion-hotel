package com.example.hotel_c.Data;

import com.example.hotel_c.Model.Chambre;
import com.example.hotel_c.Repository.ChambreRepository;
import org.hibernate.annotations.Cache;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.slf4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseInitializer {

    private Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);

    @Bean
    CommandLineRunner initDatabase(ChambreRepository chambreRepository) {
        return args -> {

            Chambre deluxe = new Chambre(null, "Deluxe", 250f, "2025-12-01", "http://localhost:8092/images/deluxe.jpg", 2);
            Chambre doubleRoom = new Chambre(null, "Double", 150f, "2025-12-01", "http://localhost:8092/images/double.jpg", 2);
            Chambre familyRoom = new Chambre(null, "Family Room", 300f, "2025-12-01", "http://localhost:8092/images/family_room.jpg", 4);
            Chambre simple = new Chambre(null, "Simple", 100f, "2025-12-01", "http://localhost:8092/images/simple.JPEG", 1);
            Chambre suite = new Chambre(null, "Suite", 400f, "2025-12-01", "http://localhost:8092/images/suite.jpg", 3);

            chambreRepository.save(deluxe);
            chambreRepository.save(doubleRoom);
            chambreRepository.save(familyRoom);
            chambreRepository.save(simple);
            chambreRepository.save(suite);

            logger.info("Preloading chambres: " + deluxe.getType());
            logger.info("Preloading chambres: " + doubleRoom.getType());
            logger.info("Preloading chambres: " + familyRoom.getType());
            logger.info("Preloading chambres: " + simple.getType());
            logger.info("Preloading chambres: " + suite.getType());
        };
    }

}

