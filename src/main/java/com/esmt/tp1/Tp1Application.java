package com.esmt.tp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.esmt.tp1.services.Ecole;

@SpringBootApplication
@ComponentScan("com.esmt.tp1.*")
public class Tp1Application implements CommandLineRunner {

	@Value("${school.name}")
	private String schoolName;
	@Value("${school.address}")
	private String schoolAddress;

	///@Autowired(required = false)
	//@Qualifier("espSchool")
	private  Ecole school;

	//@Autowired(required = false)
	//@Qualifier("espSchool")
	private Ecole school2;

	public Tp1Application(Ecole ecole, Ecole ecole2){
		this.school = ecole;
		this.school2 = ecole2;
	}

	public static void main(String[] args) {
		SpringApplication.run(Tp1Application.class, args);

		
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		//Ecole ecole = new Ecole();
		//ecole.setId(1L);
		if(null != school && null != school2) {
			school.setNom( schoolName);
			school.setAdresse( schoolAddress);

			System.out.println("Voici le nom de l'école: "+school.getNom());
			System.out.println("Son adresse est :"+ school.getAdresse());


			

			System.out.println("Voici le nom de l'école 2: "+school2.getNom());
			System.out.println("L' adresse de l'ecole 2 est :"+ school2.getAdresse());
		
		}
		else {
			System.out.println("Rien a afficher, revenez plus tard !!");
		}
	}
	

}
