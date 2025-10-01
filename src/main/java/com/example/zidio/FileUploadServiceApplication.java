package com.example.zidio;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.zidio.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class FileUploadServiceApplication {
	
	public static void main(String[]args) {
		SpringApplication.run(FileUploadServiceApplication.class, args);
	}

}