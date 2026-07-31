package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserRequest;
import com.example.demo.entity.User;
import com.example.demo.service.UserServiceImpl;

@RestController
@RequestMapping("/user")
public class UserController {

	private UserServiceImpl userService;

/*
    Constructor Injection	
	public UserController(UserServiceImpl userService) {
		this.userService = userService;
	} */
	
//	Setter Injection
	@Autowired
	public void setUserService(UserServiceImpl userService) {
		this.userService = userService;
	}
	
	@PostMapping(value = "/save")
	public ResponseEntity<User> createUser(@RequestBody UserRequest userRequest) {
		
		return new ResponseEntity<User>(userService.createUser(userRequest), HttpStatus.CREATED);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<User>> getUsers() {
		
		return new ResponseEntity<List<User>>(userService.getUsers(), HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<Void> deleteUser(@PathVariable(value = "userId") Integer id) {
		userService.deleteUser(id);
		return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
	}
	
}