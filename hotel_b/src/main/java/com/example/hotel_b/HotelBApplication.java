package com.example.hotel_b;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@EntityScan(basePackages = "com.example.hotel_b.Model")
@EnableJpaRepositories(basePackages = "com.example.hotel_b.Repository")
@SpringBootApplication
public class HotelBApplication implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/");
    }
	public static void main(String[] args) {
		SpringApplication.run(HotelBApplication.class, args);
	}

}
