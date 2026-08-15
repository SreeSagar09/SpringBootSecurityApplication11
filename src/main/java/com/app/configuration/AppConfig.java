package com.app.configuration;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	
	@Bean
	public FilterRegistrationBean<UserJwtTokenValidationFilter> userJwtTokenFilterRegistrationBean(UserJwtTokenValidationFilter userJwtTokenValidationFilter){
		FilterRegistrationBean<UserJwtTokenValidationFilter> filterRegistrationBean = new FilterRegistrationBean<UserJwtTokenValidationFilter>(userJwtTokenValidationFilter);
		
		/* This will enable or disable the filter registration with servlet container. */
		/* But still this filter is allowed to execute inside the spring security filter chain. */
		filterRegistrationBean.setEnabled(false);
		
		return filterRegistrationBean;
	}
	
	@Bean
	public FilterRegistrationBean<CompanyApiKeyAuthenticationFilter> companyApiKeyFilterRegistrationBean(CompanyApiKeyAuthenticationFilter companyApiKeyAuthenticationFilter){
		FilterRegistrationBean<CompanyApiKeyAuthenticationFilter> filterRegistrationBean = new FilterRegistrationBean<CompanyApiKeyAuthenticationFilter>(companyApiKeyAuthenticationFilter);
		
		/* This will enable or disable the filter registration with servlet container. */
		/* But still this filter is allowed to execute inside the spring security filter chain. */
		filterRegistrationBean.setEnabled(false);
		
		return filterRegistrationBean;
	}
}
