package com.saad.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.saad.dto.EmployeeRequestDTO;
import com.saad.dto.EmployeeResponseDTO;
import com.saad.entity.Employee;
import com.saad.exception.EmployeeNotFoundException;
import com.saad.repository.EmployeeRepository;
import com.saad.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService 
{	
	private EmployeeRepository repository;
	private PasswordEncoder passwordEncoder;

	public EmployeeServiceImpl(EmployeeRepository repository, PasswordEncoder passwordEncoder) 
	{
		this.repository = repository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO requestDTO) {

	    // Convert DTO → Entity
	    Employee employee = new Employee();

	    employee.setName(requestDTO.getName());
	    employee.setDepartment(requestDTO.getDepartment());
	    employee.setSalary(requestDTO.getSalary());
	    employee.setPassword(passwordEncoder.encode(requestDTO.getPassword()));
	    employee.setRole(requestDTO.getRole());

	    // Save into Database
	    Employee savedEmployee = repository.save(employee);

	    // Convert Entity → Response DTO
	    EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

	    responseDTO.setId(savedEmployee.getId());
	    responseDTO.setName(savedEmployee.getName());
	    responseDTO.setDepartment(savedEmployee.getDepartment());
	    responseDTO.setSalary(savedEmployee.getSalary());

	    return responseDTO;
	}

	@Override
	public List<Employee> getAllEmployees(){
		return repository.findAll();
	}

	@Override
	public Employee getEmployeeById(Integer id) {
		/*
		 * Optional<Employee> optional = repository.findById(id);
		 * 
		 * if(optional.isPresent()) { return optional.get(); }
		 * 
		 * return null;
		 * 
		 * 
		 * 
		 * return optional.orElse(null);
		 */
		
		return repository.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee Not Found with id : "+id));
	}

	@Override
	public Employee updateEmployee(Integer id, Employee employee) {
		Employee exisitingEmployee = repository.findById(id).orElse(null);

		if (exisitingEmployee == null) {
			return null;
		}

		exisitingEmployee.setName(employee.getName());
		exisitingEmployee.setDepartment(employee.getDepartment());
		exisitingEmployee.setSalary(employee.getSalary());

		return repository.save(exisitingEmployee);
	}

	@Override
	public boolean deleteEmployee(Integer id) {
		Employee employee = repository.findById(id).orElse(null);
		if (employee == null) {
			return false;
		}

		repository.delete(employee);

		return true;
	}

	@Override
	public Page<Employee> getEmployees(int page, int size) 
	{
		Pageable pageable = PageRequest.of(page, size);
		return repository.findAll(pageable);
	}

	@Override
	public List<Employee> getEmployeesSorted(){

	    //return repository.findAll(Sort.by("name").descending());
		return repository.findAll(Sort.by("salary").descending());
	}

	@Override
	public List<Employee> getEmployeesByDepartment(String department)
	{
	    return repository.findByDepartment(department);
	}

	@Override
	public List<Employee> findByDepartmentIgnoreCase(String department) 
	{
		 return repository.findByDepartment(department);
	}

	@Override
	public List<Employee> findByNameStartingWith(String prefix) 
	{
		return repository.findByNameStartingWith(prefix);
	}
	
	
	
}
