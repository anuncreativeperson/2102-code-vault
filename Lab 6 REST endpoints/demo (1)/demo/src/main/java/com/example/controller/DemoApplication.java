package com.example.controller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// This is the Spring Boot startup class for the REST application.
// @SpringBootApplication finds MyRestController,
// @RestController mappings become available.
@SpringBootApplication
public class DemoApplication {

    // The main method starts the Spring application and embedded web server.
    // Once running, MyRestController receives HTTP requests at its mapped URLs.
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}

//Snatched from the demo example, did not realize this was necessary to run the program
