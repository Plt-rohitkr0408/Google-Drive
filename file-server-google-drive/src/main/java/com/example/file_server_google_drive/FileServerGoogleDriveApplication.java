package com.example.file_server_google_drive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class FileServerGoogleDriveApplication {

	public static void main(String[] args) {
		SpringApplication.run(FileServerGoogleDriveApplication.class, args);
	}

}
