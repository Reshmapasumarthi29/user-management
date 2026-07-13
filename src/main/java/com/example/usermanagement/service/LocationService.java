package com.example.usermanagement.service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.usermanagement.dtos.CityDTO;
import com.example.usermanagement.dtos.CountryDTO;
import com.example.usermanagement.dtos.StateDTO;
import com.example.usermanagement.entities.CityEntity;
import com.example.usermanagement.entities.CountryEntity;
import com.example.usermanagement.entities.StateEntity;
import com.example.usermanagement.exception.ResourceNotFound;
import com.example.usermanagement.repository.CityRepository;
import com.example.usermanagement.repository.CountryRepository;
import com.example.usermanagement.repository.StateRepository;

@Service
public class LocationService {

	@Autowired
	private CountryRepository countryRepository;
	
	@Autowired
	private StateRepository stateRepository;
	
	
	@Autowired
	private CityRepository cityRepository;


	
	
	public List<CountryDTO> getAllCountries(){
		List<CountryEntity> countries = countryRepository.findAll();
		List<CountryDTO> countryDtos = new ArrayList<>();
		for(CountryEntity country : countries) {
			
			CountryDTO countryDto = new CountryDTO();
			BeanUtils.copyProperties(country, countryDto);
			countryDtos.add(countryDto);
		}
		
		return countryDtos;
	}
	
	
	public List<StateDTO> getStates(int id){
		
		
		if(countryRepository.existsById(id)) {
		List<StateEntity> states = stateRepository.findByCountry_CountryId(id);
		//System.out.println(states);
		List<StateDTO> stateDtos = new ArrayList<>();
		for(StateEntity state: states) {
			StateDTO stateDto = new StateDTO();
			BeanUtils.copyProperties(state, stateDto);
			stateDto.setCountryId(state.getCountry().getCountryId());
		    //System.out.println(stateDto);
			stateDtos.add(stateDto);
		}
		return stateDtos;
		}
		else {
			throw new ResourceNotFound("country not exist with id "+ id);
		}
		
	}
	
	
	public List<CityDTO> getCities(int id){
		
		if(stateRepository.existsById(id)) {
		List<CityEntity> cities = cityRepository.findByState_StateId(id);
		List<CityDTO> cityDtos = new ArrayList<>();
		for(CityEntity city : cities) {
			CityDTO cityDto = new CityDTO();
			BeanUtils.copyProperties(city, cityDto);
			cityDto.setStateId(city.getState().getStateId());
			cityDtos.add(cityDto);
		}
		return cityDtos;
		}
		else {
			throw new ResourceNotFound("state not exist with id");
		}
	}
	
	
	
	
	
}
