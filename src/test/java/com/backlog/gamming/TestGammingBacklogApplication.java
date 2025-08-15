package com.backlog.gamming;

import org.springframework.boot.SpringApplication;

public class TestGammingBacklogApplication {

	public static void main(String[] args) {
		SpringApplication.from(GammingBacklogApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
