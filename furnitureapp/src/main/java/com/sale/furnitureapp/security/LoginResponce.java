package com.sale.furnitureapp.security;

import com.sale.furnitureapp.dtos.UserDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponce {
	
	private String token;
	private UserDto userDto;
	
}