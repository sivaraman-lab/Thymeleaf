package com.example.thymeleafdemo.security;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.thymeleafdemo.model.Person;
import com.example.thymeleafdemo.model.Roles;
import com.example.thymeleafdemo.repository.PersonRepository;


@Component
public class ThymeLeafSecurityAuthenticator implements AuthenticationProvider {
	
	@Autowired
	private PersonRepository  personRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		// TODO Auto-generated method stub
		
		String email= authentication.getName();
		String pwd = authentication.getCredentials().toString();
		
		Optional<Person> user = personRepository.readByEmail(email);
		
		if(!user.isEmpty() && passwordEncoder.matches(pwd, user.get().getPwd())) {
			return new UsernamePasswordAuthenticationToken(user.get().getEmail(),null, getGrantedAuthorities(user.get().getRoles()));
		}else {
			throw new BadCredentialsException("Invalid credentials");
		}
		
	}

	private List<GrantedAuthority> getGrantedAuthorities(Roles roles) {
		// TODO Auto-generated method stub
		
		List<GrantedAuthority> grantedAuthorities =new ArrayList<>();
		grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_"+roles.getRoleName()));
		return grantedAuthorities;
	}

	@Override
	public boolean supports(Class<?> authentication) {
		// TODO Auto-generated method stub
		return authentication.equals(UsernamePasswordAuthenticationToken.class);
	}

}
