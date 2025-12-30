package com.sale.furnitureapp.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sale.furnitureapp.dtos.UserDto;
import com.sale.furnitureapp.entities.User;
import com.sale.furnitureapp.repository.UserRepository;
import com.sale.furnitureapp.security.LoginRequest;
import com.sale.furnitureapp.security.LoginResponce;
import com.sale.furnitureapp.security.jwt.JwtUtils;


@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtUtils jwtUtils;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponce> login(@RequestBody LoginRequest loginRequest){
		String email = loginRequest.getEmail();
		String password = loginRequest.getPassword();
		
		Authentication authenticate = null;
		try {
			authenticate = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(email, password));
		} catch (BadCredentialsException e) {
			System.out.println("bad credentials");
			return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
		}
		
		SecurityContextHolder.getContext().setAuthentication(authenticate);
		User user = (User) authenticate.getPrincipal();
		String token = jwtUtils.generateTokenFromUsername(user);
		
		LoginResponce loginResponse = new LoginResponce();
		loginResponse.setToken(token);
		UserDto userDto = modelMapper.map(user, UserDto.class);
		loginResponse.setUserDto(userDto);
		
		return new ResponseEntity<>(loginResponse, HttpStatus.OK);
	}
}


