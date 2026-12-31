package com.example.akshay.service.impl;

import org.springframework.stereotype.Service;

import com.example.akshay.dto.RoleRequest;
import com.example.akshay.entity.Role;
import com.example.akshay.mapper.RoleMapper;
import com.example.akshay.repository.RoleRepository;
import com.example.akshay.service.RoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService{
	
	private final RoleRepository roleRepository;
	
	private final RoleMapper roleMapper;

	@Override
	public void createRole(RoleRequest roleRequest) {
		Role role = roleMapper.toEntity(roleRequest);
		roleRepository.save(role);
	}

}
