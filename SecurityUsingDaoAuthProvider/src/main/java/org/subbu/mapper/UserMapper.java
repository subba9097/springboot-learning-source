package org.subbu.mapper;

import org.mapstruct.Mapper;
import org.subbu.dto.SignupRequest;
import org.subbu.dto.SignupResponse;
import org.subbu.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
	
	 User toEntity(SignupRequest signupRequest);
	 
	 SignupResponse toDto(User user);

}
