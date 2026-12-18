package org.subbu.service;

import org.subbu.dto.LoginRequest;
import org.subbu.dto.SignupRequest;
import org.subbu.dto.SignupResponse;

public interface UserService {
	
	public SignupResponse register(SignupRequest signupRequest);
	
	public String login(LoginRequest loginRequest);

}
