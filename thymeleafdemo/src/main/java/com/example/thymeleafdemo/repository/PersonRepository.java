package com.example.thymeleafdemo.repository;

import org.springframework.stereotype.Repository;

import com.example.thymeleafdemo.model.Person;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface PersonRepository extends JpaRepository<Person,Integer> {
	
	
	Optional<Person> readByEmail(String email);

}
