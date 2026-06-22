package com.esmt.tp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.esmt.tp1.services.Ecole;

@SpringBootApplication
@ComponentScan("com.esmt.tp1.*")
public class Tp1Application implements CommandLineRunner {

	@Autowired
	private  Ecole ecole;

	public static void main(String[] args) {
		SpringApplication.run(Tp1Application.class, args);

		
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		//Ecole ecole = new Ecole();
		//ecole.setId(1L);
		//ecole.setNom( "ESMT");
		//ecole.setAdresse( "Colobanne");

		System.out.println("Voici le nom de l'école: "+ecole.getNom());
		System.out.println("Son adresse est :"+ ecole.getAdresse());
	}
	

}
