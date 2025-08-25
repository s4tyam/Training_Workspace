package com.sutherland.aadhar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AadharDetailsAppl {
	public static void main(String[] args) {
		SpringApplication.run(AadharDetailsAppl.class, args);

	}

}
