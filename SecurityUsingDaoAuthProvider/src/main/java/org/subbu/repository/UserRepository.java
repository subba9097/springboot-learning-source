package org.subbu.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.subbu.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	Optional<User> findByEmail(String email);

}
