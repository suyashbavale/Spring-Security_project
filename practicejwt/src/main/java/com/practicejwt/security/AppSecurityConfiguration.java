package com.practicejwt.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class AppSecurityConfiguration {
	
	@Autowired
	JwtFilter jwtFilter;
	
	@Bean
	public SecurityFilterChain getSecurityChain(HttpSecurity httpSecurity) {
		
		System.out.println("App  Security Configuration rule..");
		return httpSecurity.csrf(csrf->csrf.disable())
		.cors(csrf->csrf.disable())
		.authorizeHttpRequests(reqs->reqs.requestMatchers("/public/**")
				.permitAll().anyRequest()
				.authenticated())
		.addFilterBefore(this.jwtFilter, UsernamePasswordAuthenticationFilter.class).build();
	}
	
	@Bean
	BCryptPasswordEncoder getCrypPassword() {
		return new BCryptPasswordEncoder();
	}
	
	
	@Bean
	AuthenticationManager getAuthenticationManager(AuthenticationConfiguration configration) {
		return configration.getAuthenticationManager();
	}
	
	
	
	
	
	
	
	
}
