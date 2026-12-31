package com.example.akshay.repository;

import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.akshay.entity.Role;
import com.example.akshay.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);

	@Query("SELECT r FROM User u JOIN u.roles r WHERE u.id = :id")
	Set<Role> findRolesByUserId(@Param("id") Long id);

}
