package com.ticketpulse;

import org.springframework.boot.SpringApplication;

public class TestTicketpulseApplication {

	public static void main(String[] args) {
		SpringApplication.from(TicketpulseApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
