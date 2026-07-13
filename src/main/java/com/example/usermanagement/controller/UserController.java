package com.example.usermanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.usermanagement.dtos.ApiResponse;
import com.example.usermanagement.dtos.LoginDTO;
import com.example.usermanagement.dtos.QuoteDTO;
import com.example.usermanagement.dtos.ResetPasswdDTO;
import com.example.usermanagement.dtos.UserDTO;
import com.example.usermanagement.service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {
	
	@Autowired
	private UserService userservice;

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<UserDTO>> register(@Valid @RequestBody UserDTO userDto){
		
	     UserDTO user =	userservice.register(userDto);
		
	     ApiResponse< UserDTO> response = new ApiResponse<>();
	     response.setStatus(201);
	     response.setMessage("user registered");
	     response.setData(user);
	     
	     return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	
	@GetMapping("/login")
	public ResponseEntity<ApiResponse<UserDTO>> login(@Valid @RequestBody LoginDTO loginDto){
		
		UserDTO user = userservice.login(loginDto);
		ApiResponse<UserDTO> response = new ApiResponse<>();
		response.setStatus(200);
		response.setMessage("Login sucessful");
		response.setData(user);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@PostMapping("/resetpassword")
	public ResponseEntity<ApiResponse<UserDTO>> resetPassword(@Valid @RequestBody ResetPasswdDTO resetDto){
		
		UserDTO user = userservice.resetPasswd(resetDto);
		
		ApiResponse<UserDTO> response = new ApiResponse<>();
		response.setStatus(200);
		response.setMessage("Password updated");
		response.setData(user);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@GetMapping("/dashboard")
	public ResponseEntity<ApiResponse<QuoteDTO>> getRandomQuote(){
		
		QuoteDTO quote =  userservice.randomQuote();
		ApiResponse< QuoteDTO> response = new ApiResponse<>();
		response.setStatus(200);
		response.setMessage("quote");
		response.setData(quote);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
