package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Tiny little startup file. Run this and Spring wakes up, finds the controllers,
 * starts MVC stuff, and turns on the little web server. Easy when it works.
 */
@SpringBootApplication
public class WebsiteApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebsiteApplication.class, args);
	}

}
