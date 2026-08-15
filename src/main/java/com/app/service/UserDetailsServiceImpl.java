package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.app.configuration.CustomUserDetails;
import com.app.model.User;
import com.app.repository.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		CustomUserDetails customUserDetails = null;
		User user = userRepository.findByUserName(username);
		if(user != null) {
			customUserDetails = new CustomUserDetails(user);
		}else {
			customUserDetails = new CustomUserDetails(new User());
		}
		
		return customUserDetails;
	}

}
