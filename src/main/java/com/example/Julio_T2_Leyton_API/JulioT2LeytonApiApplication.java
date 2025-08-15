package com.example.Julio_T2_Leyton_API;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JulioT2LeytonApiApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(JulioT2LeytonApiApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("🌐 Tu aplicación está disponible en: http://localhost:8080");
	}
}
