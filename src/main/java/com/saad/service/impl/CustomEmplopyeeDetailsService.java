package com.saad.service.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.saad.entity.Employee;
import com.saad.repository.EmployeeRepository;

@Service
public class CustomEmplopyeeDetailsService implements UserDetailsService
{

	private final EmployeeRepository repository;

	public CustomEmplopyeeDetailsService(EmployeeRepository repository) {
	    this.repository = repository;
	}

	@Override
	public UserDetails loadUserByUsername(String name)
	        throws UsernameNotFoundException {

	    Employee employee = repository.findByName(name)
	            .orElseThrow(() ->
	                    new UsernameNotFoundException("Employee Not Found"));

	    return org.springframework.security.core.userdetails.User
	            .withUsername(employee.getName())
	            .password(employee.getPassword())
	            .roles(employee.getRole())
	            .build();
	}
}