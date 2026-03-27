package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@Controller
public class UserController {
	@Autowired
	UserService userService;	
	
	@GetMapping("/")
	public String displaySignUpPage()
	{
		return "index";
	}
	
	@PostMapping("/register")
	public String registerUser(@ModelAttribute  User user)
	{
		userService.registerUser(user);
		System.out.println("Login successfull");
		return "login";
	}
}
