package com.example.hotel_b.Data;

import com.example.hotel_b.Model.Chambre;
import com.example.hotel_b.Repository.ChambreRepository;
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

                Chambre deluxe = new Chambre(null, "Deluxe", 250f, "2025-12-01", 
                "http://localhost:8091/images/deluxe.jpg", 2);
                Chambre doubleRoom = new Chambre(null, "Double", 150f, "2025-12-01",
                    "http://localhost:8091/images/double.jpg", 2);
            Chambre familyRoom = new Chambre(null, "Family Room", 300f, "2025-12-01", "http://localhost:8091/images/family_room.jpg", 4);
            Chambre simple = new Chambre(null, "Simple", 100f, "2025-12-01", "http://localhost:8091/images/simple.jpg", 1);
            Chambre suite = new Chambre(null, "Suite", 400f, "2025-12-01", "http://localhost:8091/images/suite.jpg", 3);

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

