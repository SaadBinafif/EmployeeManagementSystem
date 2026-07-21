package com.saad.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.saad.dto.EmployeeRequestDTO;
import com.saad.dto.EmployeeResponseDTO;
import com.saad.entity.Employee;
import com.saad.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController 
{
	
	// constructor injection
	private EmployeeService service;
	
	public EmployeeController(EmployeeService service)
	{
		this.service = service;
	}
	
	
	/* old 
	 * @GetMapping("/employees") public List<Employee> getAllEmployees() { return
	 * service.getAllEmployees(); }
	 */
	
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployee()
	{
		List<Employee> employees = service.getAllEmployees();
		return ResponseEntity.ok(employees);
	}
	
	/* old
	 * @PostMapping("/employees") public Employee saveEmployee(@RequestBody Employee
	 * employee) { return service.saveEmployee(employee); }
	 */
	
	@PostMapping
	public ResponseEntity<EmployeeResponseDTO> saveEmployee(@Valid @RequestBody EmployeeRequestDTO requestDTO)
	{
		EmployeeResponseDTO  response = service.saveEmployee(requestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id)
	{
		return ResponseEntity.ok(service.getEmployeeById(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id, @RequestBody Employee employee) 
	{
		Employee updateEmployee = service.updateEmployee(id, employee);
		
		if(updateEmployee == null)
		{
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok(updateEmployee);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable Integer id)
	{
		boolean deleted = service.deleteEmployee(id);
		if(!deleted)
		{
			return ResponseEntity.notFound().build();
 		}
		
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/page")
	public ResponseEntity<Page<Employee>> getEmployees(@RequestParam int page, @RequestParam int size)
	{
		return ResponseEntity.ok(service.getEmployees(page, size));
	}
	
	@GetMapping("/sort")
	public ResponseEntity<List<Employee>>getSortedEmployees(){

	    return ResponseEntity.ok(service.getEmployeesSorted());
	}
	
	@GetMapping("/department/{department}")
	public ResponseEntity<List<Employee>>getEmployeesByDepartment(@PathVariable String department)
	{
		return ResponseEntity.ok(service.getEmployeesByDepartment(department));
	}
	
	@GetMapping("/name/{name}")
	public ResponseEntity<List<Employee>>getNames(@PathVariable String name)
	{
		return ResponseEntity.ok(service.findByNameStartingWith(name));
	}
	
}

