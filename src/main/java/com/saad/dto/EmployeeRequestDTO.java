package com.saad.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EmployeeRequestDTO
{
	 @NotBlank(message = "Employee name is required")
	    private String name;

	    @NotBlank(message = "Department is required")
	    private String department;

	    @Positive(message = "Salary must be greater than zero")
	    private Double salary;

	    private String password;

	    private String role;
	    
		public String getRole() {
			return role;
		}

		public void setRole(String role) {
			this.role = role;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getDepartment() {
			return department;
		}

		public void setDepartment(String department) {
			this.department = department;
		}

		public Double getSalary() {
			return salary;
		}

		public void setSalary(Double salary) {
			this.salary = salary;
		}
	    
	    
}
