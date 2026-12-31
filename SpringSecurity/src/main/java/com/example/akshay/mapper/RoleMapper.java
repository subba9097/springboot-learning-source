package com.example.akshay.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.akshay.dto.RoleRequest;
import com.example.akshay.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {
	
	@Mapping(target ="id" , ignore = true)
	Role toEntity(RoleRequest roleRequest);

}
