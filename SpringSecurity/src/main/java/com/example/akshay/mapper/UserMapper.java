package com.example.akshay.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.akshay.dto.SignupRequest;
import com.example.akshay.dto.SignupResponse;
import com.example.akshay.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

	@Mapping(target = "roles", ignore = true)
	@Mapping(target = "id", ignore = true)
	User toEntity(SignupRequest signupRequest);
	
	SignupResponse toDto(User user);

}
