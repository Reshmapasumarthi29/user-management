package com.example.usermanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.usermanagement.entities.CityEntity;

public interface CityRepository extends JpaRepository<CityEntity, Integer>{
	
	public List<CityEntity> findByState_StateId(Integer id);

}
