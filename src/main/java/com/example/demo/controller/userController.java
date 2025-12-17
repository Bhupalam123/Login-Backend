package com.example.demo.controller;

//import java.util.HashMap;
import java.util.List;
//import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.loginDto;
import com.example.demo.entity.users;
import com.example.demo.repository.usersRepository;
import com.example.demo.service.usersService;
import com.example.demo.utility.jwtUtil;

@RestController
@RequestMapping
public class userController {
	@Autowired
	private usersService userSer;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private jwtUtil jwtutil;

	@Autowired
	private usersRepository usersRepo;

	@GetMapping("/greet")
	public String greet() {
		List<users> data = usersRepo.findAll();
		return "welcome app is running "+data.toString();
	}
	
	@PostMapping("/register")
	public String userRegister(@RequestBody users user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userSer.register(user);
	}
	
	@GetMapping("/")
	public String welcome() {
		return "welcome app to the home page ";
	}
	
	@PostMapping("/auth/login")
	public String userLogin(@RequestBody loginDto logindto) {
		
		Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(logindto.getEmail(), logindto.getPassword()));
		System.out.println("auth obj : "+ auth);
		SecurityContextHolder.getContext().setAuthentication(auth);
		String token = jwtutil.generateToken(auth);
		
		return logindto.toString()+"login successfull : "+"Bearer "+token;
		


	}

	@GetMapping("/welcome")
	public String customWelcom(){
		return "welcome to the authenticated page";
	}

	
	
	

}
