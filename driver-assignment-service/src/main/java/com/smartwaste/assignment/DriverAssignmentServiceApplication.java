package com.smartwaste.assignment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.smartwaste")
public class DriverAssignmentServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DriverAssignmentServiceApplication.class, args);
	}

}
