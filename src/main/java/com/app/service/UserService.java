package com.app.service;

import com.app.dto.UserDTO;
import com.app.model.User;

public interface UserService {
	
	public User saveUser(UserDTO userDTO);
	
	public User updateUser(UserDTO userDTO);
	
	public UserDTO getUser(Integer userId);
	
	public UserDTO buildUserDTO(User user);
}