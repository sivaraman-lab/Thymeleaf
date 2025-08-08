package com.example.thymeleafdemo.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.thymeleafdemo.model.Contact;
import com.example.thymeleafdemo.service.ContactService;

import jakarta.validation.Valid;


@Controller
public class ContactController {
	
	@Autowired
	private ContactService contactService;

	
	private static Logger log= LoggerFactory.getLogger(ContactController.class);
	
	@RequestMapping(value = {"/contact"})
	public String getContact(Model model) {
		model.addAttribute("contact",new Contact());
		return "contact.html";
	}
	
//	@PostMapping(value = {"/saveMsg"})
//	public ModelAndView saveMessage(@RequestParam(name="name") String name, @RequestParam(name="mobileNum") String mobileNo,
//			@RequestParam(name="email") String emailId , @RequestParam(name="subject") String sub,@RequestParam(name="message") String txt) {
//		
//		log.info("Name ->"+name);
//		log.info("Mobile ->"+mobileNo);
//		log.info("Email -> "+emailId);
//		log.info("Subject ->"+sub);
//		log.info("message ->"+txt);
//		
//		return new ModelAndView("redirect:/contact");
//	}
	
	@RequestMapping(value= {"/saveMsg"},method = RequestMethod.POST)
	public String saveMessage(@Valid @ModelAttribute Contact contact , Errors errors) {
		
		if(errors.hasErrors()) {
			log.error("Validation Failed due to" + errors.toString());
			return "contact.html";
		}
		contactService.saveMessageDetails(contact);
		return "redirect:/contact";
		
	}
	
	
	@RequestMapping(value= {"/displayMessages"},method = RequestMethod.GET)
	public ModelAndView displayMessages(Model model) {
		
		List<Contact> contactLsit= contactService.displayOpenContacts();
		
		ModelAndView modelAndView= new ModelAndView("messages.html");
		
		modelAndView.addObject("contactMsgs",contactLsit);
		
		return modelAndView;
		
	}
	
	
	@RequestMapping(value= {"/closeMsg"},method = RequestMethod.GET)
	public String closeMessage(@RequestParam int id) {
		
		contactService.updateMsgStatus(id);
		return "redirect:/displayMessages";
		
	}
	
	
		
}
