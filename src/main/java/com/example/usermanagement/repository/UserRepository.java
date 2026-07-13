package com.example.usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.usermanagement.entities.UserEntity;
import java.util.List;



public interface UserRepository extends JpaRepository<UserEntity, Integer>{

	public boolean existsByEmail(String email);
	
	public UserEntity  findByEmail(String email);
}
