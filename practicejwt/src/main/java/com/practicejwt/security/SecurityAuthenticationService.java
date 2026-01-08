package com.practicejwt.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import com.practicejwt.users.entity.Users;
import com.practicejwt.users.repo.UsersJpaRepository;

@Component
public class SecurityAuthenticationService implements UserDetailsService{
	
	@Autowired
	UsersJpaRepository jpa;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Optional<Users> op = jpa.findById(email);
		
		if(op.isPresent()) {
			System.out.println("User Details are Present");
			return op.get();
		}
		else 
		{
			System.out.println("User details not present");
			throw new UsernameNotFoundException("User data not present: "+email);
		}
	}

}
