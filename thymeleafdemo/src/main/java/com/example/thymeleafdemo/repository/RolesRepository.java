package com.example.thymeleafdemo.repository;

import org.springframework.stereotype.Repository;

import com.example.thymeleafdemo.model.Roles;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface RolesRepository extends JpaRepository<Roles,Integer> {

	
	Roles findByRoleName(String roleName);
}
