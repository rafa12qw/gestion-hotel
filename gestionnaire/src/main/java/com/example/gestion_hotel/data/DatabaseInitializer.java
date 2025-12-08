package com.example.gestion_hotel.data;

import com.example.gestion_hotel.Models.Agence;
import com.example.gestion_hotel.repository.AgenceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
    public class DatabaseInitializer {
    
        private Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);
    
        @Bean
        CommandLineRunner initDatabase( AgenceRepository agenceRepository) {
            return args -> {
    
    
    
    
    
                Agence agence1 = new Agence("agence1", "Agence Parisienne", "pass1", 10f,
                        "http://localhost:8084/agenceA/api/");
                Agence agence2 = new Agence("agence2", "Agence Lyonnaise", "pass2", 15f,
                        "http://localhost:8085/agenceB/api/");

    
    
    
    
    
                agenceRepository.save(agence1);
                agenceRepository.save(agence2);

    
                logger.info("Preloading agencies: " + agence1.getNom());
                logger.info("Preloading agencies: " + agence2.getNom());

            };
        }
    
    
    
    }