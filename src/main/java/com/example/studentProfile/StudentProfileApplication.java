package com.example.studentProfile;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class StudentProfileApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentProfileApplication.class, args);
	}

}
