package com.example.akshay.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.akshay.dto.RoleRequest;
import com.example.akshay.service.RoleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {

	private final RoleService roleService;

	@PostMapping("/create")
	public ResponseEntity<Void> addRole(@RequestBody RoleRequest roleRequest) {
		roleService.createRole(roleRequest);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

}
