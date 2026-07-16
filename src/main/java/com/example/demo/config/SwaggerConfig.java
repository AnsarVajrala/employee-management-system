package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Component
public class SwaggerConfig {
	@Bean
	public OpenAPI customerOpenAPI() {
		return new OpenAPI()
		.info(new Info()
				.title("Employee Management System API")
				.version("1.0")
				.description("Spring Boot REST APIs for Employee, Department and Project Managment" ));
	}
}
