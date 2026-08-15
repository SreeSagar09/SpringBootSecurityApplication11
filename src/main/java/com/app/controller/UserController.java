package com.app.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.UserDTO;
import com.app.model.User;
import com.app.service.UserService;
import com.app.util.CommonUtil;

@RestController
@RequestMapping(path = "/user")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping(path = "/saveUser")
	public ResponseEntity<Map<String, Object>> saveUser(@RequestBody UserDTO userDTO){
		
		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			User user = userService.saveUser(userDTO);
			
			userDTO = userService.buildUserDTO(user);
			
			responseEntity = new ResponseEntity<>(Map.of("user", userDTO), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
	
	@PutMapping(path = "/updateUser")
	public ResponseEntity<Map<String, Object>> updatedUser(@RequestBody UserDTO userDTO){
		
		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			User user = CommonUtil.getCurrentUser();
			
			userDTO.setUserId(user.getUserId());
			
			user = userService.updateUser(userDTO);
			
			userDTO = userService.buildUserDTO(user);
			
			responseEntity = new ResponseEntity<>(Map.of("user", userDTO), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
	
	@GetMapping(path = "/getUser")
	public ResponseEntity<Map<String, Object>> getUser(){
		
		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			User user = CommonUtil.getCurrentUser();
			UserDTO userDTO = userService.getUser(user.getUserId());
			
			responseEntity = new ResponseEntity<>(Map.of("user", userDTO), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
}