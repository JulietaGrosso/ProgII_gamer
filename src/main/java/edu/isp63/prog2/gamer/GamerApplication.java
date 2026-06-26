package edu.isp63.prog2.gamer;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GamerApplication {

	public static void main(String[] args) {

		SpringApplication.run(GamerApplication.class, args);

	}

@Bean
public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
	return args -> {
		System.out.println("Iniciando Spring Boot en gamerApplication.");
		};
	}

}