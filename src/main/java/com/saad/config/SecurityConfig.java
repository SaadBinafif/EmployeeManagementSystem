package com.saad.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.saad.security.CustomAccessDeniedHandler;
import com.saad.security.CustomAuthenticationEntryPoint;

@Configuration
public class SecurityConfig
{
	private final CustomAuthenticationEntryPoint authenticationEntryPoint;
	private final CustomAccessDeniedHandler accessDeniedHandler;

	public SecurityConfig(CustomAuthenticationEntryPoint authenticationEntryPoint,
	                      CustomAccessDeniedHandler accessDeniedHandler) {

	    this.authenticationEntryPoint = authenticationEntryPoint;
	    this.accessDeniedHandler = accessDeniedHandler;
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception 
	{

	    http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers(HttpMethod.GET, "/employees/**")
	            .hasAnyRole("ADMIN", "USER")
	            
	            .requestMatchers(HttpMethod.POST,"/employees/**")
	            .hasRole("ADMIN")
	            
	            .requestMatchers(HttpMethod.PUT,"/employees/**")
	            .hasRole("ADMIN")
	            
	            .requestMatchers(HttpMethod.DELETE,"/employees/**")
	            .hasRole("ADMIN")
	            .anyRequest().authenticated()
	        ).exceptionHandling(exception -> exception
	                .authenticationEntryPoint(authenticationEntryPoint)
	                .accessDeniedHandler(accessDeniedHandler)
	        )
	        .httpBasic(Customizer.withDefaults());

	    return http.build();
	}	
	
	@Bean
	PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	
	
	
	
	
	
	
	
	
	
}







