package com.example.demo.service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entity.users;
import com.example.demo.repository.usersRepository;

@Service
public class usersService implements UserDetailsService{
	
	@Autowired
	private usersRepository userRepo;

	public String register(users user) {
		// TODO Auto-generated method stub
		users saved_user = userRepo.save(user);
		return "user saved with details : "+saved_user.toString();
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Optional<users> saved_user = Optional.ofNullable(userRepo.findByEmail(username).orElseThrow( ()-> new UsernameNotFoundException("user not found with this email")));
		HashSet<String> roles = new HashSet<String>();
		roles.add("User");
		
		return new User(saved_user.get().getEmail(),saved_user.get().getPassword(),authorities(roles));
	}
	
	public Collection<? extends GrantedAuthority> authorities(HashSet<String> roles){
		
		return roles.stream().map(role -> new SimpleGrantedAuthority(role)).collect(Collectors.toSet());
		
	}
	
	

}
