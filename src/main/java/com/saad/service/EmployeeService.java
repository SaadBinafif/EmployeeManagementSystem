package com.saad.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.saad.dto.EmployeeRequestDTO;
import com.saad.dto.EmployeeResponseDTO;
import com.saad.entity.Employee;

public interface EmployeeService 
{
	EmployeeResponseDTO saveEmployee(EmployeeRequestDTO requestDTO);
	
	List<Employee> getAllEmployees();
	
	Employee getEmployeeById(Integer id);
	
	Employee updateEmployee(Integer id, Employee employee);
	
	boolean deleteEmployee(Integer id);
	
	Page<Employee> getEmployees(int page, int size);
	List<Employee> getEmployeesSorted();
	
	List<Employee> getEmployeesByDepartment(String department);
	List<Employee> findByDepartmentIgnoreCase(String department);
	List<Employee> findByNameStartingWith(String prefix);
}
