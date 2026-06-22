package com.esmt.tp1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.esmt.tp1.services.Ecole;

@Configuration
public class EcoleConfig {


    @Bean
    public Ecole toto(){

        Ecole monEcole = new Ecole();

        monEcole.setId(2L);
        monEcole.setNom("ESP");
        monEcole.setAdresse("Fann Hock");

        return monEcole;


    }
    
}
