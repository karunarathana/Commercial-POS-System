package com.mmobile.pos;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.TimeZone;

@SpringBootApplication
public class PosApplication {

	@PostConstruct
	public void init() {
		// Set JVM default timezone to Sri Lanka
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Colombo"));
		System.out.println("Application timezone set to: Asia/Colombo");
	}

	public static void main(String[] args) {
		SpringApplication.run(PosApplication.class, args);
	}
	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder(){
		return new BCryptPasswordEncoder();
	}

}
