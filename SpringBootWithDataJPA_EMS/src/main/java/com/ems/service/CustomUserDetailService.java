package com.ems.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ems.entity_model.User;
import com.ems.repository.UserRepository;

@Service
public class CustomUserDetailService implements UserDetailsService
{
	@Autowired
	private UserRepository repo;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) 
	{
		User user = repo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("user not found"));
		
		return org.springframework.security.core.userdetails.User.
				withUsername(user.getUsername()).
				password(user.getPassword()).
				authorities("ROLE_" + user.getRoles()).
				build();
	
	}
	
}
