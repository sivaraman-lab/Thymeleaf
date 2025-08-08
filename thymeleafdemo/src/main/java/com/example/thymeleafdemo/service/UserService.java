package com.example.thymeleafdemo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.thymeleafdemo.constants.ThymeleafConstants;
import com.example.thymeleafdemo.model.Person;
import com.example.thymeleafdemo.model.Roles;
import com.example.thymeleafdemo.repository.PersonRepository;
import com.example.thymeleafdemo.repository.RolesRepository;

@Service
public class UserService {
	
private static Logger log= LoggerFactory.getLogger(UserService.class);
	
	@Autowired
	private PersonRepository personRepository;
	
	@Autowired
	private RolesRepository rolesRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	public boolean createNewUser(Person person) {
		
		boolean isSaved =false;
		
		Roles role = rolesRepository.findByRoleName(ThymeleafConstants.STUDENT_ROLE);
		person.setRoles(role);
		
		person.setPwd(passwordEncoder.encode(person.getPwd()));
		person = personRepository.save(person);
		
		if(person !=null && person.getPersonId()>0) {
			isSaved= true;
		}
		
		return isSaved;
		
	}

}
