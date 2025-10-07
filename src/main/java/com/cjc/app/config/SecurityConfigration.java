package com.cjc.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfigration
{
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity httpSecurity) throws Exception
	{
		httpSecurity.csrf().disable()
		.authorizeHttpRequests()
		.antMatchers("/student").hasAnyAuthority("STUDENT","PRINCIPLE")
		.antMatchers("/teacher").hasAnyAuthority("TEACHER","PRINCIPLE")
		.antMatchers("/principle").hasAuthority("PRINCIPLE")
		.antMatchers("/welcome").permitAll()
		.antMatchers("/home").permitAll()
		.and()
		.formLogin()
		.and()
		.httpBasic();
		
		return httpSecurity.build();
		
	}

}
