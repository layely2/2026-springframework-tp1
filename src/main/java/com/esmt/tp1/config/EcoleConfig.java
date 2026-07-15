package com.esmt.tp1.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.esmt.tp1.services.Ecole;

@Configuration
public class EcoleConfig {

    @Value("${ecole.nom}")
    private String nomEcole;
    @Value("${ecole.adresse}")
    private String adresseEcole;

    @Bean(name = "espSchool")
    @Scope("prototype")
    public Ecole toto(){

        Ecole monEcole = new Ecole();

        monEcole.setId(2L);
        monEcole.setNom(nomEcole);
        monEcole.setAdresse(adresseEcole);

        return monEcole;


    }
    
}
