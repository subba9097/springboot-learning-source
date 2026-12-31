package org.subbu.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/intro")
public class DemoController {

	@GetMapping("/greet")
	@PreAuthorize("hasRole('ADMIN')")
	public String greetings() {
		return "Hello Subbu";
	}
	
	@GetMapping("/show-details")
	public String showDetails() {
		return "subbu gadidha";
	}

}
