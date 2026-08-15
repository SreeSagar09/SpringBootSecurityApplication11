package com.app.configuration;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.app.util.JwtServiceUtil;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class UserJwtTokenValidationFilter extends OncePerRequestFilter {
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain) throws ServletException, IOException {
		
		try {
			String authorization = httpServletRequest.getHeader("Authorization");
			
			if(authorization != null && !authorization.trim().isEmpty()) {
				authorization = authorization.replace("Bearer ", "");
				
				String userName = JwtServiceUtil.extractUsername(authorization);
				
				UserDetails userDetails = userDetailsService.loadUserByUsername(userName);
				
				Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
				if(userName != null && !userName.trim().isEmpty() && authentication == null) {
					if(JwtServiceUtil.isTokenValid(authorization, userDetails)) {
						UsernamePasswordAuthenticationToken usersPasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
						
						usersPasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpServletRequest));
						SecurityContextHolder.getContext().setAuthentication(usersPasswordAuthenticationToken);
					}
				}
			}
			
			filterChain.doFilter(httpServletRequest, httpServletResponse);
		} catch (ExpiredJwtException eje) {
			httpServletResponse.setContentType(MediaType.APPLICATION_JSON_VALUE);
			httpServletResponse.setStatus(HttpStatus.FORBIDDEN.value());
			
			PrintWriter printWriter = httpServletResponse.getWriter();
			printWriter.print("{\"accessToken\":\"Access token expired.\"}");
		} catch(JwtException je) {
			httpServletResponse.setContentType(MediaType.APPLICATION_JSON_VALUE);
			httpServletResponse.setStatus(HttpStatus.FORBIDDEN.value());
			
			PrintWriter printWriter = httpServletResponse.getWriter();
			printWriter.print("{\"accessToken\":\"Token exception.\"}");
		} catch (Exception e) {
			throw e;
		}
	}
}
