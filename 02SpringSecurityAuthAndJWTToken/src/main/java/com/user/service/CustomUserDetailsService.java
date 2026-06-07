package com.user.service;

import java.util.List;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.user.model.UserEntity;
import com.user.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	private UserRepository repo;
		
	public CustomUserDetailsService(UserRepository repo) {
		this.repo=repo;
	}
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		UserEntity user = repo.findByUsername(username);
		
		if(user == null) {
			System.out.println("No user has been found");
			throw new UsernameNotFoundException("user not found");
			
		}
		return User
				.withUsername(user.getUsername())
				.password(user.getPassword())
				.roles(user.getRole())
				.build();
	}
	
	public List<UserEntity> getAllUsers(){
		return repo.findAll();
	}
	
	public UserEntity addUser(UserEntity user) {
		return repo.save(user);
	}

}
