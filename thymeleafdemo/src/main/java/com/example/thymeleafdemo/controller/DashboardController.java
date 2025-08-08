package com.example.thymeleafdemo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.thymeleafdemo.model.Person;
import com.example.thymeleafdemo.repository.PersonRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class DashboardController {
	
	
	@Autowired
	private PersonRepository personRepository;
	
	@RequestMapping(value="/dashboard")
	public String displayDashboard(Model model,Authentication authentication, HttpSession session) {
		
		Optional<Person> person = personRepository.readByEmail(authentication.getName());
		
		model.addAttribute("username", person.get().getName());
		model.addAttribute("roles", authentication.getAuthorities().toString());
		 if(null != person.get().getEazyClass() && null != person.get().getEazyClass().getName()){
	            model.addAttribute("enrolledClass", person.get().getEazyClass().getName());
	        }
		session.setAttribute("loggedInPerson", person.get());
		//throw new RuntimeException();
		return "dashboard.html";
		
	}
		
	

}
