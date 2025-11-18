package com.TASK1.restapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class Task1Application extends SpringBootServletInitializer {

	
     
    @Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		
		return application.sources(Task1Application.class);
	}

	public static void main(String[] args) {
        SpringApplication.run(Task1Application.class, args);
    }
}
