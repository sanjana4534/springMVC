package com.example.springMVC.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.springMVC.Repository.UserRepository;
import com.example.springMVC.entity.User;

@Service
public class UserService {
	@Autowired
private UserRepository repository;
	public User loginuser(String username, String password) {

		User dbuser = UserRepository.findByUsernameAndPassword(username, password);

		return dbuser;
	}

	public User registeruser(User user) {

		User reguser = repository.save(user);

		return reguser;
	}

}
