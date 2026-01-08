package com.practicejwt.users.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.practicejwt.users.entity.ChangePassword;
import com.practicejwt.users.entity.LoginDto;
import com.practicejwt.users.entity.Users;
import com.practicejwt.users.repo.UsersJpaRepository;

@Service
public class UsersService {
	@Autowired
	UsersJpaRepository userjpa;
	
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;
	
	public String createUser(Users user) {
		
		Optional<Users> option = userjpa.findById(user.getEmail());
		if(!option.isPresent()) {
			user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
			userjpa.save(user);
			return "registered successfull";
		}
		else {
			return "you have already register";
		}
	}

	public String changePass(ChangePassword password) {

	    Optional<Users> op = userjpa.findById(password.getEmail());

	    if (op.isPresent()) {
	        Users user = op.get();   // existing user
	        user.setPassword(bCryptPasswordEncoder.encode(password.getNewPassword()));
	        userjpa.save(user);
	        return "Password changed successfully";
	    }

	    return "Invalid email";
	}

	public String signInUser(LoginDto login) {
		userjpa.findById(login.getEmail()).toString();
		return "Login Successfully";
	}
	
}
