package com.example.thymeleafdemo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class LoginController {
	
	
	@RequestMapping(value="/login",method = {RequestMethod.GET,RequestMethod.POST})
	public String displayLoginPage(@RequestParam (value="error",required=false) String error,
			@RequestParam (value="logout",required=false) String logout,
			@RequestParam (value="register",required=false) String register,
			Model model) {
		
		
		String errorResponse = null;
		if(null != error) {
			errorResponse = "Login Failed. Please enter correct username or password";
		}if(null != logout) {
			errorResponse = "Logout Successful";
		}if(null != register) {
			errorResponse = "Registration is successfull.";
		}
		
		model.addAttribute("errorMessage",errorResponse);
		return "login.html";
	}	
	@RequestMapping(value="/logout", method = RequestMethod.GET)	
	public String logoutPage(HttpServletRequest request,HttpServletResponse response) {
		
		Authentication auth=SecurityContextHolder.getContext().getAuthentication();
		if(null!=auth) {
			new SecurityContextLogoutHandler().logout(request,response,auth);
		}
		
		return "redirect:/login?logout=true";
		
	}

}
