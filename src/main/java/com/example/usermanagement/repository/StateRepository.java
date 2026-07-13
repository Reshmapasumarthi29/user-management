package com.example.usermanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.usermanagement.entities.StateEntity;


public interface StateRepository extends JpaRepository<StateEntity, Integer>{
	

	public List<StateEntity> findByCountry_CountryId(Integer countryId);
	
	
	

}
