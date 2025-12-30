package com.sale.furnitureapp.dtos;

import com.sale.furnitureapp.validators.PasswordMatch;

//import jakarta.validation.constraints.Max;
//import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@PasswordMatch
public class UserDto {
	
	private String id;
	
	@NotNull(message = "First Name cannot be null")
	@NotBlank(message = "First Name cannot be blank")
	@Size(min = 2, max = 40,message = "Size cannot be valid size")
	private String firstName;
	
	@NotNull(message = "Last Name cannot be null")
	@NotBlank(message = "Last Name cannot be blank")
	@Size(min = 2, max = 40,message = "Size cannot be valid size")
	private String lastName;
	
	@NotNull(message = "Password cannot be null")
	@NotBlank(message = "Password cannot be blank")
	@Pattern(regexp = "^((?=\\S*?[A-Z])(?=\\S*?[a-z])(?=\\S*?[0-9]).{6,})\\S$")
	private String password;
	

//	private long contactNumber;
	
//	@NotNull(message = "Address cannot be null")
//	@NotBlank(message = "Address cannot be blank")
//	@Size(min = 10, max = 140,message = "Size cannot be valid size")
//	private String address;
	
//	private enum gender{
//		Male,
//		Female,
//		Other
//	}
	
	private String confirmPassword;
	
	@Pattern(regexp = "^((?!\\.)[\\w\\-_.]*[^.])(@\\w+)(\\.\\w+(\\.\\w+)?[^.\\W])$")
	private String email;
	
//	@Min(10)
//	@Max(100)
//	private int age;

}
