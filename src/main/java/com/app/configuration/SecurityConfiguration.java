package com.app.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfiguration {
	@Autowired
	private UserJwtTokenValidationFilter userJwtTokenValidationFilter;
	
	@Autowired
	private CompanyApiKeyAuthenticationFilter companyApiKeyAuthenticationFilter;
	
	@Bean
	@Order(1)
	public SecurityFilterChain UsersSecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
		httpSecurity
		.securityMatcher("/authentication/**", "/user/**") /* This tells spring security which requests should use that particular SecurityFilterChain */
		.csrf(csrf->csrf.disable())
		.authorizeHttpRequests(requests->requests
				.requestMatchers("/authentication/doAuthenticate", "/user/saveUser")
				.permitAll()
				.anyRequest()
				.authenticated())
		.addFilterBefore(userJwtTokenValidationFilter, UsernamePasswordAuthenticationFilter.class)
		.sessionManagement(management->management
				.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		
		return httpSecurity.build();
	}
	
	@Bean
	@Order(2)
	public SecurityFilterChain companySecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
		httpSecurity
		.securityMatcher("/company/**") /* This tells spring security which requests should use that particular SecurityFilterChain */
		.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(requests->requests
				.requestMatchers("/company/saveCompany")
				.permitAll()
				.anyRequest()
				.authenticated())
		.addFilterBefore(companyApiKeyAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
		.sessionManagement(management->management
				.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

		return httpSecurity.build();
	}
	
	@Bean 
	public PasswordEncoder passwordEncoder() { 
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}
}
