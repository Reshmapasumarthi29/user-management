package com.example.usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.usermanagement.entities.CountryEntity;


public interface CountryRepository extends JpaRepository<CountryEntity, Integer>{

}
