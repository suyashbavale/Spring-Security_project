package com.practicejwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.practicejwt.util.JwtUtil;

@RestController
public class JwtController {
	@Autowired
	JwtUtil jwtUtil;
	
	@PostMapping("/login/{username}")
	public String login(@PathVariable String username) {
		return jwtUtil.genereteToken(username);
	}
	
	@GetMapping("/get")
	public String getUserId(@RequestHeader("Authorization") String token){
		return jwtUtil.getUserName(token);
	}
	
	@GetMapping("/check")
	public boolean isValidate(@RequestHeader("Authorization") String token) {
		return jwtUtil.isValid(token);
	}
	
	@GetMapping("/check/{name}")
	public boolean validate(@RequestHeader("Authorization") String token, @PathVariable String name) {
		return jwtUtil.validate(token, name);
	}
}
