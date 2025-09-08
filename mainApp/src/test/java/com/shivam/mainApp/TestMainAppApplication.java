package com.shivam.mainApp;

import org.springframework.boot.SpringApplication;

public class TestMainAppApplication {

	public static void main(String[] args) {
		SpringApplication.from(MainAppApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
