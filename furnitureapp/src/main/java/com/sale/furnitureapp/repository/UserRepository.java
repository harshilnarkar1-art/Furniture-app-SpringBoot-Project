package com.sale.furnitureapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sale.furnitureapp.entities.User;

public interface UserRepository extends JpaRepository<User, String> {
	
	Optional<User> findByEmail(String email);
	boolean existsByEmail(String email);
	
	

}
