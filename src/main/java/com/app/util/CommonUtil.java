package com.app.util;

import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.app.configuration.CustomUserDetails;
import com.app.model.Company;
import com.app.model.User;

public class CommonUtil {
	
	public static String generateApiKey() {
		UUID uuid = UUID.randomUUID();
		
		return uuid.toString();
	}
	
	public static Company getCurrentCompany() {
		try {
			Company company = null;
			
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			
			if(authentication != null && authentication.isAuthenticated()) {
				if(authentication.getPrincipal() instanceof Company) {
					company = (Company) authentication.getPrincipal();
				}
			}
			
			return company;
		} catch (Exception e) {
			throw e;
		}
	}
	
	public static User getCurrentUser() {
		User users = null;
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if(authentication != null && authentication.isAuthenticated()) {
			Object object = authentication.getPrincipal();
			
			if(object instanceof CustomUserDetails) {
				users = ((CustomUserDetails) object).getUsers();
			}
		}
		
		return users;
	}
}
