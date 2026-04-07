package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class WelcomeController {

	@GetMapping("/")
	public String getMessage() {
		
		System.out.println("SpringBootRestFulWebApplication.getMessage()2");
		System.out.println("SpringBootRestFulWebApplication.getMessage()3");
		return "Hello Hi ! This is Spring Boot";
		
	}
	
	
	@GetMapping("/getData")
	public String getData() {
		
		System.out.println("SpringBootRestFulWebApplication.getMessage()1");
		return "Hello Hi ! This is Spring Boot 2";
		
	}
}
