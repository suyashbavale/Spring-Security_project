package com.practicejwt.users.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practicejwt.users.entity.Users;

public interface UsersJpaRepository extends JpaRepository<Users, String>{
	
}
