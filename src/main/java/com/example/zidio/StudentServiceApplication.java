package com.example.zidio;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDiscoveryClient
@SpringBootApplication
public class StudentServiceApplication {
	public static void main(String[]args) {
		SpringApplication.run(StudentServiceApplication.class, args);
	}

}