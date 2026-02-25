package com.example.multisede;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class MultisedeApplication {

	public static void main(String[] args) {
		SpringApplication.run(MultisedeApplication.class, args);
	}

}
