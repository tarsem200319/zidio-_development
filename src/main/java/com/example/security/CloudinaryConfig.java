package com.example.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.ObjectUtils;

@Configuration
public class CloudinaryConfig {
	
	public CloudinaryConfig(String string, String string2, String string3, String string4, String string5,
			String string6, String string7, boolean b) {
	}

	@Bean
	public CloudinaryConfig cloudnary() {
		return new CloudinaryConfig(
				"cloud_name",
				"your_cloud_name",
				"api_key",
				"your_api_key",
				"api_secret",
				"our_api_secret",
				"secure",true);
	}

}