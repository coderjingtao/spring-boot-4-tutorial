package com.codeandcry.restapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.resilience.annotation.EnableResilientMethods;

@SpringBootApplication
@EnableResilientMethods
public class App {

    static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

}
