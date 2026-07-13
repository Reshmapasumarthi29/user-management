package com.example.usermanagement.service;

import java.security.SecureRandom;

import org.springframework.stereotype.Service;


@Service
public class PasswordGeneratorService {

	public String generatePassword(int passwordLength) {
		
		SecureRandom secureRandom = new SecureRandom();
		
		String chars ="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		
		StringBuilder password = new StringBuilder();
		
		for(int i =0; i<passwordLength; i++) {
		    
			int index =secureRandom.nextInt(chars.length());
			password.append(chars.charAt(index));
		}
	
		
		return password.toString();
	}
}
