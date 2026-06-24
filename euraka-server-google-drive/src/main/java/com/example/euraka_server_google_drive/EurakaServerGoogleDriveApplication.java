package com.example.euraka_server_google_drive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurakaServerGoogleDriveApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurakaServerGoogleDriveApplication.class, args);
	}

}
