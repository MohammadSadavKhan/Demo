package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.service.StudentService;
import com.example.demo.service.StudentServiceImpl;

@Configuration
public class AppConfig {

	@Bean
	public StudentService studentService() {
		System.out.println("Call AppConfig");
		return new StudentServiceImpl();
	}
}
