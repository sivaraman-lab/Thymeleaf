package com.example.thymeleafdemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ThymeLeafSecurityConfig {
	
	
	@Bean
	public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
		
		
		//Permit all request to APIs
//		http.authorizeHttpRequests().anyRequest().permitAll();
//		http.formLogin();
//		http.httpBasic();
//		
		
		//Deny all request to APIs
//		http.authorizeHttpRequests().anyRequest().denyAll()
//		.and().formLogin().and().httpBasic();
		
		
		//permit request to individual API
		http.csrf().ignoringRequestMatchers("/saveMsg").ignoringRequestMatchers("/public/**").ignoringRequestMatchers("/api/**").and()
		
		//commented due to shifting of db from h2 to mysql
		//ignoringRequestMatchers(PathRequest.toH2Console()).and()
//		.csrf().disable()
		.authorizeHttpRequests()
		.requestMatchers("/home").permitAll().
		requestMatchers("/dashboard").authenticated().
		requestMatchers("/displayMessages").hasRole("ADMIN").
		requestMatchers("/displayProfile").authenticated().
		requestMatchers("/updateProfile").authenticated().
		requestMatchers("/student/**").hasRole("STUDENT").
		requestMatchers("/closeMsg/**").hasRole("ADMIN").
		requestMatchers("/admin/**").hasRole("ADMIN").
		requestMatchers("/").permitAll().
		requestMatchers("/profile/**").permitAll().
		requestMatchers("/explorer/**").authenticated().
		requestMatchers("/api/**").authenticated().
		requestMatchers("/holidays/**").permitAll().
		requestMatchers("/contact").permitAll().
		requestMatchers("/saveMsg").permitAll().
		requestMatchers("/courses").permitAll().
		requestMatchers("/about").permitAll().
		requestMatchers("/assets/**").permitAll().
		requestMatchers("/login").permitAll().
		requestMatchers("/public/**").permitAll().
		requestMatchers("/logout").permitAll().
		
		
		//commented due to shifting of db from h2 to mysql
		//requestMatchers(PathRequest.toH2Console()).permitAll()
		
		and().formLogin().loginPage("/login")
		.defaultSuccessUrl("/dashboard").failureUrl("/login?error=true").permitAll().
		and().logout().logoutSuccessUrl("/login?logout=true").invalidateHttpSession(true).permitAll()
		.and().httpBasic();
		
		
		//commented due to shifting of db from h2 to mysql
		//http.headers().frameOptions().disable();
		
		
		return http.build();
		
	}

	
//	Inmemory roles configuration
//	@Bean
//	public InMemoryUserDetailsManager userDetails() {
//		
//		UserDetails user= User.withDefaultPasswordEncoder().
//				username("user").password("12345").
//				roles("USER").build();
//		
//		UserDetails admin= User.withDefaultPasswordEncoder().
//				username("admin").password("12345").
//				roles("ADMIN").build();
//		
//				
//		return new InMemoryUserDetailsManager(user,admin) ;
//		
//	}
	
	
	
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
}
