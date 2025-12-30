package com.sale.furnitureapp.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sale.furnitureapp.dtos.UserDto;
import com.sale.furnitureapp.entities.AppRole;
import com.sale.furnitureapp.entities.Cart;
import com.sale.furnitureapp.entities.Role;
import com.sale.furnitureapp.entities.User;
import com.sale.furnitureapp.repository.CartRepository;
import com.sale.furnitureapp.repository.RoleRepository;
import com.sale.furnitureapp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private CartRepository cartRepository;

	@Override
	public UserDto createUser(UserDto userDto) {
	    // Map DTO to entity
	    User user = modelMapper.map(userDto, User.class);

	    // Encode password
	    user.setPassword(this.passwordEncoder.encode(user.getPassword()));

	    // Assign default role
	    Role role = roleRepository.findByRoleName(AppRole.ROLE_USER)
	            .orElseThrow(() -> new RuntimeException("Role Not Found"));
	    user.setRole(role);

	    // Save user first
	    User savedUser = userRepository.save(user);

	    // Create cart and associate with saved user
	    Cart cart = new Cart();
	    cart.setUser(savedUser);
	    cartRepository.save(cart);

	    // Convert saved user back to DTO
	    UserDto savedDto = modelMapper.map(savedUser, UserDto.class);
	    return savedDto;
	}

}
