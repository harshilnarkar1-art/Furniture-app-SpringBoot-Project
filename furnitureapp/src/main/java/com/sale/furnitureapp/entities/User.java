package com.sale.furnitureapp.entities;

import java.util.Arrays;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@ToString(exclude = "cart") // avoid recursive toString with Cart.user
public class User implements UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;
	
	private String firstName;
	
	private String lastName;
	
//	private long contactNumber;
	
//	private String address;
	
//	private enum gender{
//		Male,
//		Female,
//		Other
//	}
	private String password;
	
	@Column(unique = true)
	private String email;
	
//	private Integer age;
	
	@OneToOne(mappedBy = "user")
	@JsonBackReference
	private Cart cart;
	
	
	@ManyToOne
	@JsonManagedReference
	private Role role;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return Arrays.asList((new SimpleGrantedAuthority(role.getRoleName().toString())));

	}

	@Override
	public String getUsername() {
		// Use email as the username for authentication/JWT subject
		return this.email;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", password=" + password
				+ ", email=" + email + "]";
	}
	
	
}
