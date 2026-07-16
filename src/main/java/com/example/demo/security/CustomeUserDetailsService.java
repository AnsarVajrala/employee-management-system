package com.example.demo.security;


import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.UserRepository;
import com.example.demo.entity.User;

@Service
public class CustomeUserDetailsService implements UserDetailsService {
	private final UserRepository userRepository;
	
	public CustomeUserDetailsService(UserRepository userRepository) {
		this.userRepository=userRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user =userRepository.findByUsername(username)
				.orElseThrow(() ->new UsernameNotFoundException("User not found"));
		System.out.println("Username :"+ user.getUserName());
		System.out.println("Password :"+ user.getPassword());
		System.out.println("Role :"+ user.getRole());
		return org.springframework.security.core.userdetails.User.
				withUsername(user.getUserName()).password(user.getPassword()).roles(user.getRole()).build();
		
	}

}
