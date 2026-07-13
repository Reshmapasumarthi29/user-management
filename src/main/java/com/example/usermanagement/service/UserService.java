package com.example.usermanagement.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.usermanagement.dtos.LoginDTO;
import com.example.usermanagement.dtos.QuoteDTO;
import com.example.usermanagement.dtos.ResetPasswdDTO;
import com.example.usermanagement.dtos.UserDTO;
import com.example.usermanagement.entities.UserEntity;
import com.example.usermanagement.exception.EmailExistsException;
import com.example.usermanagement.exception.InvalidCredentialsException;
import com.example.usermanagement.exception.MismatchPasswordException;
import com.example.usermanagement.exception.ResourceNotFound;
import com.example.usermanagement.repository.CityRepository;
import com.example.usermanagement.repository.CountryRepository;
import com.example.usermanagement.repository.StateRepository;
import com.example.usermanagement.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private  PasswordGeneratorService passwordGeneratorService;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CountryRepository countryRepository;
	
	@Autowired
	private StateRepository stateRepository;
	
	@Autowired
	private CityRepository cityRepository;

	
	 

      public UserDTO register(UserDTO userDto) {
    	   
    	  boolean isExist = userRepository.existsByEmail(userDto.getEmail());
    	  UserDTO resposnseDto = new UserDTO();
    	  
    	   
    	   if(!isExist) {
    		   
    		   if(countryRepository.existsById(userDto.getCountryId()) &&
    				   stateRepository.existsById(userDto.getStateId())&&
    				    cityRepository.existsById(userDto.getCityId())) {
    			   
    			   if(userDto.getCountryId() == stateRepository.findById(userDto.getStateId()).get().getCountry().getCountryId()
    					   &&
    					   userDto.getStateId() == cityRepository.findById(userDto.getCityId()).get().getState().getStateId()) {
    				   
    				   String password = passwordGeneratorService.generatePassword(8);
    		    		userDto.setPassword(password);
    		    		
    		    		UserEntity user = new UserEntity();
    		    		BeanUtils.copyProperties(userDto, user);
    		    		user.setCountry(countryRepository.findById(userDto.getCountryId()).get());
    		    		user.setState(stateRepository.findById(userDto.getStateId()).get());
    		    		user.setCity(cityRepository.findById(userDto.getCityId()).get());
    		    		user.setFirstLogin(true);
    		    		
    		    		userRepository.save(user);
    		    		
    		    		BeanUtils.copyProperties(user, resposnseDto);
    		    	    resposnseDto.setCountryId(user.getCountry().getCountryId());
    		    	    resposnseDto.setStateId(user.getState().getStateId());
    		    	    resposnseDto.setCityId(user.getCity().getCityId());

    		    	    String subject = "password for your account";
    		    	    		
    		    	    String body = "Hello " + user.getName() + "\n" +
    		    	                   "You have successfully created your account \n" + 
    		    	    		        "here, password is " + password + "\n" +
    		    	                     "you can change your password after login";
    		    	    
    		    	    emailService.sendEmail(user.getEmail(), subject, body);
    		    	    
    		    		
    				   
    			   }
    			   else {
    				   throw new EmailExistsException("state and city and country not belong to same. please check");
    			   }
    			   
    			   
    		   }
    		   else {
    			   throw new ResourceNotFound("country or state or city does not exist");
    		   }
    		  
    		
    		return resposnseDto;
    
    	   }
    	   else {
    		   throw new EmailExistsException("Email already exists");
    	   }
    	  
    	  
      }
      
      public UserDTO login(LoginDTO loginDto) {
    	  
    	  UserEntity user = userRepository.findByEmail(loginDto.getEmail());
    	  System.out.println(user);
    	  
    	  UserDTO userDto = new UserDTO();
    	  if(user != null && loginDto.getPassword().equals(user.getPassword())) {
    		  
    		  BeanUtils.copyProperties(user, userDto);
    		  userDto.setCountryId(user.getCountry().getCountryId());
    		  userDto.setStateId(user.getState().getStateId());
    		  userDto.setCityId(user.getCity().getCityId());
    		  
    		  return userDto;
    	  }
    	  
    	  else {
    		  throw new InvalidCredentialsException("Invalid email or password");
    	  }
    	  
      }
      
      
      
      public UserDTO resetPasswd(ResetPasswdDTO resetDto) {
    	  
    	  UserEntity user = userRepository.findByEmail(resetDto.getEmail());
    	  UserDTO userDto = new UserDTO();
    	
    	  if(user != null && resetDto.getOldPassword().equals(user.getPassword())) {
    		  
    		  if(resetDto.getNewPassword().equals(resetDto.getConfirmPassword())) {
    			  
    			  
    				  user.setFirstLogin(false);
    			      user.setPassword(resetDto.getNewPassword());
    			      userRepository.save(user);
    			      BeanUtils.copyProperties(user, userDto);
    			      userDto.setCountryId(user.getCountry().getCountryId());
    			      userDto.setStateId(user.getState().getStateId());
    			      userDto.setCityId(user.getCity().getCityId());
    			      
    			  return userDto;
    			  
    		  }
    		  else {
    			  throw new MismatchPasswordException("password doesn't match");
    		  }
    	  }
    	  else {
    		  throw new InvalidCredentialsException("invalid email or password");
    	  }
      }
      
      
      public QuoteDTO randomQuote() {
    	  
    	  RestTemplate restTemplate = new RestTemplate();
    	  String url = "https://dummyjson.com/quotes/random";
    	  return restTemplate.getForObject(url, QuoteDTO.class);  
    	  
      }
      
  
     
    

}
