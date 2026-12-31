package com.example.akshay.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class SignupResponse {
	
	private Long id;
	
	private String email;	
	
	private LocalDate dob;
	
	private String gender;

}
