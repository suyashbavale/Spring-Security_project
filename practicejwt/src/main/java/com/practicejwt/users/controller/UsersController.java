package com.practicejwt.users.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practicejwt.users.entity.ChangePassword;
import com.practicejwt.users.entity.LoginDto;
import com.practicejwt.users.entity.Users;
import com.practicejwt.users.repo.UsersJpaRepository;
import com.practicejwt.users.service.UsersService;
import com.practicejwt.util.JwtUtil;

@RestController
public class UsersController {
	
	@Autowired
	UsersJpaRepository jpa;
	
	@Autowired	
	UsersService userService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@RequestMapping("/public/api/create-user")
	public String registerUser(@RequestBody Users user) {
		return userService.createUser(user);
	}
	
	@RequestMapping("/api/delete/{email}")
	public String deleteByEmail(@PathVariable String email) {
		jpa.deleteById(email);
		return "Deleted..";
	}
	
	@RequestMapping("/api/change-password")
	public String changePassword(@RequestBody ChangePassword password) {
		userService.changePass(password);
		return "Password Changed..";
	}
	
	@RequestMapping("/public/api/login-user")
	public ResponseEntity<String> signInUser(@RequestBody LoginDto login) {
		UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(login.getEmail(), login.getPassword());
		try {
		authenticationManager.authenticate(authenticationToken);
		}
		catch(BadCredentialsException e) {
			ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
		}
		String token = jwtUtil.genereteToken(login.getEmail());
		return ResponseEntity.ok().header("Authorization", token).body("Login Successfully");
	}
	
	@RequestMapping("/public/get-id/{email}")
	public ResponseEntity<String> getById(@PathVariable String email){
		Optional<Users> res = jpa.findById(email);
		return ResponseEntity.status(HttpStatus.FOUND).body(res.get()+"");
	}
}
