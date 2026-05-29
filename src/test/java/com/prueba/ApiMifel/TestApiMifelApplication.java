package com.prueba.ApiMifel;

import org.springframework.boot.SpringApplication;

public class TestApiMifelApplication {

	public static void main(String[] args) {
		SpringApplication.from(ApiMifelApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
