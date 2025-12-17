package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.users;

@Repository
public interface usersRepository extends JpaRepository<users, Long> {

	
	public Optional<users> findByEmail(String email);
}
