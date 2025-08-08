package com.example.thymeleafdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.thymeleafdemo.model.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address,Integer> {

}
