 package com.example.springMVC.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springMVC.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	public static User findByUsernameAndPassword(String username , String password) {
		
		return null;
	}

	

}
