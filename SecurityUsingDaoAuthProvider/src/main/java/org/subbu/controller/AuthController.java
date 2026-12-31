package org.subbu.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.subbu.dto.LoginRequest;
import org.subbu.dto.SignupRequest;
import org.subbu.dto.SignupResponse;
import org.subbu.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

	private final UserService userService;

	@PostMapping("/register")
	public ResponseEntity<SignupResponse> register(@RequestBody SignupRequest signupRequest) {

		return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(signupRequest));
	}

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
		return null;
	}

}
