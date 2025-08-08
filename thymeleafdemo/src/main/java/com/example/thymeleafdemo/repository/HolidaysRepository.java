package com.example.thymeleafdemo.repository;


import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.thymeleafdemo.model.Holiday;


@Repository
public interface HolidaysRepository extends CrudRepository<Holiday,String> {
	
	List<Holiday> findAll();

}
