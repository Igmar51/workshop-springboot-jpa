package com.educandiweb.corse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.educandiweb.corse.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

	
	
}
