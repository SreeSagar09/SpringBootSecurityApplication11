package com.app.service;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.dto.UserDTO;
import com.app.dto.UserDTO.UserDTOBuilder;
import com.app.model.User;
import com.app.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public User saveUser(UserDTO userDTO) {
		
		try {
			Date date = new Date();
			
			if(userDTO.getUserId() != null) {
				User existedUser = userRepository.findByUserId(userDTO.getUserId());
				if(existedUser != null) {
					return existedUser;
				}
			}
			
			User newUser = new User();
			
			newUser.setUserName(userDTO.getUserName());
			newUser.setRawPassword(userDTO.getRawPassword().trim());
			newUser.setEncPassword(passwordEncoder.encode(userDTO.getRawPassword().trim()));
			newUser.setFirstName(userDTO.getFirstName());
			newUser.setLastName(userDTO.getLastName());
			newUser.setAddress(userDTO.getAddress());
			newUser.setCreateDate(date);
			newUser.setUpdatedDate(date);
			
			newUser = userRepository.save(newUser);
			
			return newUser;
		} catch (Exception e) {
			throw e;
		}
	}

	@Override
	public User updateUser(UserDTO userDTO) {
		
		try {
			Date date = new Date();
			User existedUser = null;
			
			if(userDTO.getUserId() != null) {
				existedUser = userRepository.findByUserId(userDTO.getUserId());
				if(existedUser != null) {
					if(userDTO.getUserName() != null && !userDTO.getUserName().trim().isEmpty()) {
						existedUser.setUserName(userDTO.getUserName());
					}

					if(userDTO.getRawPassword() != null && !userDTO.getRawPassword().trim().isEmpty()) {
						existedUser.setRawPassword(userDTO.getRawPassword().trim());
						existedUser.setEncPassword(passwordEncoder.encode(userDTO.getRawPassword().trim()));
					}

					if(userDTO.getFirstName() != null && !userDTO.getFirstName().trim().isEmpty()) {
						existedUser.setFirstName(userDTO.getFirstName());
					}

					if(userDTO.getLastName() != null) {
						existedUser.setLastName(userDTO.getLastName());
					}

					if(userDTO.getAddress() != null) {
						existedUser.setAddress(userDTO.getAddress());
					}

					existedUser.setUpdatedDate(date);

					existedUser = userRepository.save(existedUser);
				}
			}
			
			return existedUser;
		} catch (Exception e) {
			throw e;
		}
	}

	@Override
	public UserDTO getUser(Integer userId) {
		
		try {
			User user = userRepository.findByUserId(userId);
			
			return buildUserDTO(user);
		} catch (Exception e) {
			throw e;
		}
	}

	@Override
	public UserDTO buildUserDTO(User user) {
		
		UserDTO userDTO = null;
		try {
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy");
			if(user != null) {
				UserDTOBuilder userDTOBuilder = new UserDTO.UserDTOBuilder(user)
						.setCreateDate(simpleDateFormat.format(user.getCreateDate()))
						.setUpdatedDate(simpleDateFormat.format(user.getUpdatedDate()));
				
				userDTO = userDTOBuilder.build();
			}else {
				userDTO = new UserDTO();
			}
		} catch (Exception e) {
			userDTO = new UserDTO();
		}
		return userDTO;
	}
}