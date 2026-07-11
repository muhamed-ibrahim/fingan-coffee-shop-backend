package com.coffee.fingan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class FinganApplication {

	public static void main(String[] args) {
        SpringApplication.run(FinganApplication.class, args);
	}

}
