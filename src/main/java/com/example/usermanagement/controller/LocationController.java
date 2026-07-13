package com.example.usermanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.usermanagement.dtos.ApiResponse;
import com.example.usermanagement.dtos.CityDTO;
import com.example.usermanagement.dtos.CountryDTO;
import com.example.usermanagement.dtos.StateDTO;
import com.example.usermanagement.service.LocationService;

@RestController
public class LocationController {

	@Autowired
	private LocationService locationService;
	
	@GetMapping("/countries")
	public ResponseEntity<ApiResponse<List<CountryDTO>>> getAllCountries(){
		List<CountryDTO> countries =locationService.getAllCountries();
		ApiResponse<List<CountryDTO>> response = new ApiResponse<>();
        response.setStatus(200);
        response.setMessage("List of countries");
        response.setData(countries);
        
        return new ResponseEntity<>(response,HttpStatus.OK);
        
		
	}
	
	@GetMapping("/countries/{id}/states")
	public ResponseEntity<ApiResponse<List<StateDTO>>> getStates(@PathVariable int id){
		List<StateDTO> states = locationService.getStates(id);
		System.out.println(states);
		ApiResponse<List<StateDTO>> response = new ApiResponse<>();
		response.setStatus(200);
		response.setMessage("List of states in country");
		response.setData(states);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
		
	}
	
	@GetMapping("/states/{id}/cities")
	 public ResponseEntity<ApiResponse<List<CityDTO>>> getCities(@PathVariable int id){
		
		List<CityDTO> cities = locationService.getCities(id);
		ApiResponse<List<CityDTO>> response = new ApiResponse<>();
		response.setStatus(200);
		response.setMessage("List of cities");
		response.setData(cities);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
		 
	 }
	
	
}
