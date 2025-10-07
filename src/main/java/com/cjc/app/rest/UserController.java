package com.cjc.app.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.User;
import com.cjc.app.service.UserService;

@RestController
public class UserController 
{
	@Autowired
	private UserService userservice;

	/* ============================================================= 
	  				ResponseEntity   CRUD = PostMapping
	  ==============================================================*/
	@PostMapping(value = "/users")
	public ResponseEntity<User> adduser(@RequestBody User user) {
		User saveduser = userservice.saveUser(user);
		if (saveduser != null) 
		{
			return new ResponseEntity<User>(saveduser, HttpStatus.CREATED);
		}
		return new ResponseEntity<User>(HttpStatus.NO_CONTENT);
	}

	/* ============================================================= 
	  					CRUD = GetMapping
	  ==============================================================*/
	@GetMapping(value = "/student")
	public String studentPage() {
		return "Spring Boot REST API - Security Student Page .!";
	}

	/* ============================================================= 
						CRUD = GetMapping
	   ==============================================================*/
	@GetMapping(value = "/teacher")
	public String teacherPage() {
		return "Spring Boot REST API - Security Teacher Page .!";
	}
	/* ============================================================= 
						CRUD = GetMapping
	   ==============================================================*/

	@GetMapping(value = "/principle")
	public String principlePage() {
		return "Spring Boot REST API - Security Principle Page .!";
	}

	/* ============================================================= 
						CRUD = GetMapping
	   ==============================================================*/
	@GetMapping(value = "/welcome")
	public String welcome() {
		return "Spring Boot REST API - Security Welcome Page ";
	}

	/* ============================================================= 
						CRUD = GetMapping
	   ==============================================================*/

	@GetMapping(value = "/home")
	public String homePage() {
		return "Spring Boot REST API - Security Home Page ";
	}

}
