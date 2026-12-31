package com.example.akshay.service.impl;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.akshay.dto.LoginRequest;
import com.example.akshay.dto.SignupRequest;
import com.example.akshay.dto.SignupResponse;
import com.example.akshay.entity.Role;
import com.example.akshay.entity.User;
import com.example.akshay.mapper.UserMapper;
import com.example.akshay.repository.RoleRepository;
import com.example.akshay.repository.UserRepository;
import com.example.akshay.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final UserMapper userMapper;

	private final AuthenticationManager authenticationManager;

	private final RoleRepository roleRepository;

	@Override
	public SignupResponse signup(SignupRequest signupRequest) {

		User user = userMapper.toEntity(signupRequest);

		user.setPassword(passwordEncoder.encode(user.getPassword()));

		if (signupRequest.getRoles() == null) {
			Role role = roleRepository.findByRole("USER")
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "role not found"));
			user.setRoles(Set.of(role));
		} else {
			Set<Role> roles = signupRequest.getRoles().stream()
					.map(role -> roleRepository.findByRole(role)
							.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "role not found")))
					.collect(Collectors.toSet());
			user.setRoles(roles);
		}

		User savedUser = userRepository.save(user);
		return userMapper.toDto(savedUser);
	}

	@Override
	public String login(LoginRequest loginRequest) {
		UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),
				loginRequest.getPassword());

		Authentication authenticate = authenticationManager.authenticate(authToken);

		if (SecurityContextHolder.getContext().getAuthentication() == null) {
			SecurityContextHolder.getContext().setAuthentication(authenticate);
		}
		return "User login Successfully!";
	}

}
