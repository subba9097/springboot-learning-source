package com.example.akshay.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/test")
public class TestController {

	@GetMapping("/greet")
	@PreAuthorize("hasRole('ADMIN')")
	public String showGreetings() {
		return "welcome Sir";
	}

	@GetMapping("/display")
	@PreAuthorize("hasRole('USER')")
	public String display() {
		return "demo akshay";
	}

}
