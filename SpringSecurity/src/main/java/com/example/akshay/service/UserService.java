package com.example.akshay.service;

import com.example.akshay.dto.LoginRequest;
import com.example.akshay.dto.SignupRequest;
import com.example.akshay.dto.SignupResponse;

public interface UserService {
	
	SignupResponse signup(SignupRequest signupRequest);
	
	String login(LoginRequest loginRequest);

}
