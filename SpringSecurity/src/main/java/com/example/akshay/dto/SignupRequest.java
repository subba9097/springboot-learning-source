package com.example.akshay.dto;

import java.time.LocalDate;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequest {
	
	private String email;
	
	private String password;
	
	private LocalDate dob;
	
	private String gender;
	
	private Set<String> roles;

}
