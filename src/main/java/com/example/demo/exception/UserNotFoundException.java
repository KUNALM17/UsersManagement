package com.example.demo.exception;

public class UserNotFoundException extends RuntimeException{
	public UserNotFoundException(Long Id){
		super("Couldn't find the user with Id"+ Id);
	}
	
}
