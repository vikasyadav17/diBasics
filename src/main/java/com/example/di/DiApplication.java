package com.example.di;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DiApplication {

	public static void main(String[] args) {
		// System.setProperty("spring.config.name", "di");
		SpringApplication.run(DiApplication.class, args);
	}

}
