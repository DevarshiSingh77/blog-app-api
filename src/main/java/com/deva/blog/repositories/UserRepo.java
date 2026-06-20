package com.deva.blog.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deva.blog.model.User;

public interface UserRepo extends JpaRepository<User,Integer>{
	Optional <User> findByEmail(String email);

}
//By extending JpaRepository, you get a full set of CRUD methods for free, without writing any SQL or implementation code. Spring automatically generates the implementation at runtime.
//The two generic type parameters:
//
//User — the entity class this repository manages (maps to a database table)
//Integer — the data type of the primary key (@Id) in the User model