package com.app.configuration;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.app.model.Company;
import com.app.repository.CompanyRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CompanyApiKeyAuthenticationFilter extends OncePerRequestFilter {
	public static final String API_KEY = "api-key";
	
	@Autowired
	private CompanyRepository companyRepository;
	
	@Override
	protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain) throws ServletException, IOException {
		
		try {
			String apiKey = httpServletRequest.getHeader(API_KEY);
			
			if(apiKey != null && !apiKey.trim().isEmpty()) {
				Company company = companyRepository.findByCompanyApiKey(apiKey);
				
				if(company != null) {
					PreAuthenticatedAuthenticationToken preAuthenticatedAuthenticationToken = new PreAuthenticatedAuthenticationToken(company, null, null);
					SecurityContextHolder.getContext().setAuthentication(preAuthenticatedAuthenticationToken);
				}else {
					httpServletResponse.setContentType(MediaType.APPLICATION_JSON_VALUE);
					httpServletResponse.setStatus(HttpStatus.FORBIDDEN.value());
					
					PrintWriter printWriter = httpServletResponse.getWriter();
					printWriter.print("{\"apiKey\":\"Invalid api key.\"}");
					
					return;
				}
			}
			
			filterChain.doFilter(httpServletRequest, httpServletResponse);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
}
