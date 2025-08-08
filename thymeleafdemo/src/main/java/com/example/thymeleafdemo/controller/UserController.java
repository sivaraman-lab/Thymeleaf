package com.example.thymeleafdemo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.example.thymeleafdemo.model.Person;
import com.example.thymeleafdemo.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("public")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	private static Logger log= LoggerFactory.getLogger(UserController.class);
	
	@RequestMapping(value ="/register",method = {RequestMethod.GET})
	public String displayRegisterPage(Model model) {
		
		model.addAttribute("person",new Person());
		return "register.html";
		
	}
	
	@RequestMapping(value ="/createUser",method = {RequestMethod.POST})
	public String createNewUser(@Valid @ModelAttribute("person") Person person, Errors errors) {
		
		if(errors.hasErrors()) {
			return "register.html";
		}
		
		boolean isSaved= userService.createNewUser(person);
		
		if(isSaved) {
			return "redirect:/login?register=true";
		}else {
			return "register.html";
		}
	}

}
