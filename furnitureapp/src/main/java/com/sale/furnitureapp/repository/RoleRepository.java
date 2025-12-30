package com.sale.furnitureapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sale.furnitureapp.entities.AppRole;
import com.sale.furnitureapp.entities.Role;



public interface RoleRepository extends JpaRepository<Role, Integer> {
	
	 Optional<Role> findByRoleName(AppRole appRole);

}
