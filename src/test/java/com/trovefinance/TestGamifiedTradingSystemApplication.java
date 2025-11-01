package com.trovefinance;

import org.springframework.boot.SpringApplication;

public class TestGamifiedTradingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.from(GamifiedTradingSystemApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
