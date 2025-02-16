package com.springReact;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan("com.springReact")
@EnableJpaRepositories("com.springReact")
public class ThulirVanamApplication {

	public static void main(String[] args) {
		SpringApplication.run(ThulirVanamApplication.class, args);
		System.out.println("Hello, world!");
	}

}
