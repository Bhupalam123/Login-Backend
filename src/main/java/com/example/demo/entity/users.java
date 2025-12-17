package com.example.demo.entity;


import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class users {

	@jakarta.persistence.Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    @JsonProperty("id")
	public Long Id;
	
	public String name;
	
	@Column(unique = true)
	public String email;
	
	public String password;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public users(Long id, String name, String email, String password) {
		super();
		Id = id;
		this.name = name;
		this.email = email;
		this.password = password;
	}
	
	

	public users() {
		super();
	}

	@Override
	public String toString() {
		return "users [Id=" + Id + ", name=" + name + ", email=" + email + ", password=" + password + "]";
	}
	
	
	
}
