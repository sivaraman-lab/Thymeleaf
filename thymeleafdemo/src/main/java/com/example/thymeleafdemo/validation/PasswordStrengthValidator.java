package com.example.thymeleafdemo.validation;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.thymeleafdemo.annotation.PasswordValidator;
import com.example.thymeleafdemo.service.ContactService;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordStrengthValidator implements ConstraintValidator<PasswordValidator,String>  {
	
	private static Logger log= LoggerFactory.getLogger(PasswordStrengthValidator.class);
	
	
	List<String> weakPasswords;
	
	@Override
	public void initialize(PasswordValidator passwordValidator) {
		weakPasswords = Arrays.asList("12345","password","qwerty");
	}

	@Override
	public boolean isValid(String passwordField, ConstraintValidatorContext context) {
		// TODO Auto-generated method stub
		
		log.info("passwordField->"+passwordField);
		return (passwordField != null && (!weakPasswords.contains(passwordField)));
	}

}
