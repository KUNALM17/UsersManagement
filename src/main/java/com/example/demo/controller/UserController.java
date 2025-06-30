package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.user;
import com.example.demo.repository.UserRepo;

@RestController

public class UserController {
	
	@Autowired 
	private UserRepo userRepo;
	
	@PostMapping("/user")
	user newUser(@RequestBody user newUser) {
		return userRepo.save(newUser);
		
	}
	@GetMapping("/users")
	List<user> getAllUsers(){
		return userRepo.findAll();
	}
	@GetMapping("user/{Id}")
	user getUserById(@PathVariable Long Id) {
		return userRepo.findById(Id)
				.orElseThrow(()-> new UserNotFoundException(Id));
	}
	@PutMapping("/user/{Id}")
	user updateUser(@RequestBody user newUser, @PathVariable Long Id) {
		return userRepo.findById(Id)
				.map(User-> {
					User.setUsername(newUser.getUsername());
					User.setName(newUser.getName());
					User.setEmail(newUser.getEmail());
					return userRepo.save(User);
				})
				.orElseThrow(()-> new UserNotFoundException(Id));
	}
	@DeleteMapping("user/{Id}")
	String DeleteUser(@PathVariable Long Id) {
		if(!userRepo.existsById(Id)) {
			throw new UserNotFoundException(Id);
		}
		userRepo.deleteById(Id);
		return "User with Id "+ Id + " has been deleted.";
	}
	
}
