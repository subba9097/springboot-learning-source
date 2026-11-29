package org.subbumaaya.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PassportDetailsResponse {
	
	private Long id;

	private String passportNumber;

	private LocalDate validity;

	private Integer age;
	
	private PersonDetailsResponse personDetailsResponse;

}
