package org.subbu.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.subbu.dto.LoginRequest;
import org.subbu.dto.SignupRequest;
import org.subbu.dto.SignupResponse;
import org.subbu.entity.User;
import org.subbu.mapper.UserMapper;
import org.subbu.repository.UserRepository;
import org.subbu.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserMapper userMapper;

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final AuthenticationManager authenticationManager;

	@Override
	public SignupResponse register(SignupRequest signupRequest) {

		User user = userMapper.toEntity(signupRequest);

		user.setPassword(passwordEncoder.encode(user.getPassword()));

		User savedUser = userRepository.save(user);

		return userMapper.toDto(savedUser);
	}

	@Override
	public String login(LoginRequest loginRequest) {

		UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),
				loginRequest.getPassword());

		Authentication authenticate = authenticationManager.authenticate(authToken);

		if (authenticate.isAuthenticated()) {

			SecurityContextHolder.getContext().setAuthentication(authenticate);
		}
		return "Login completed Successfull!";
	}

}
