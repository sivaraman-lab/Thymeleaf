package com.example.thymeleafdemo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.thymeleafdemo.model.Address;
import com.example.thymeleafdemo.model.Person;
import com.example.thymeleafdemo.model.Profile;
import com.example.thymeleafdemo.repository.PersonRepository;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class UserProfileController {
	
	@Autowired
	private PersonRepository personRepository;
	
	private static Logger log= LoggerFactory.getLogger(UserProfileController.class);
	
	@RequestMapping("/displayProfile")	
	private ModelAndView displayProfile(Model model,HttpSession session) {
		
		Person person = (Person) session.getAttribute("loggedInPerson");
		ModelAndView modelAndView = new ModelAndView("profile.html");
		Profile profile =new Profile();
		profile.setName(person.getName());
		profile.setEmail(person.getEmail());
		profile.setMobileNumber(person.getMobileNumber());
		
		if(person.getAddress()!=null && person.getAddress().getAddressId()>0) {
			profile.setAddress1(person.getAddress().getAddress1());
			profile.setAddress2(person.getAddress().getAddress2());
			profile.setCity(person.getAddress().getCity());
			Integer zipcode=person.getAddress().getZipCode();
			profile.setZipCode(zipcode.toString());
			profile.setState(person.getAddress().getState());
			
		}
		modelAndView.addObject("profile",profile);
		return modelAndView;
	}
	

	@PostMapping(value = "/updateProfile")
    public String updateProfile(@Valid @ModelAttribute("profile") Profile profile, Errors errors,
                                HttpSession session)
    {
        if(errors.hasErrors()){
            return "profile.html";
        }
        Person person = (Person) session.getAttribute("loggedInPerson");
        person.setName(profile.getName());
        person.setEmail(profile.getEmail());
        person.setMobileNumber(profile.getMobileNumber());
        
        log.info("before setting address"+person.toString());
        if(person.getAddress() ==null || !(person.getAddress().getAddressId()>0)){
        	
        	Address address= new Address();
        	Integer zipCode= Integer.parseInt(profile.getZipCode());
        	
        	address.setAddress1(profile.getAddress1());
        	address.setAddress2(profile.getAddress2());
        	address.setCity(profile.getCity());
        	address.setState(profile.getState());
        	address.setZipCode(zipCode);
        	
        	person.setAddress(address);
        	
        }
    
        log.info(person.toString());
        Person savedPerson = personRepository.save(person);
        session.setAttribute("loggedInPerson", savedPerson);
        return "redirect:/displayProfile";
    }
	

}
