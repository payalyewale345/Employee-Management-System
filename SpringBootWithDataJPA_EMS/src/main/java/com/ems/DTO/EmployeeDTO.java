package com.ems.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class EmployeeDTO
{
	@NotBlank(message = "name cannot be blank")
	@Size(min = 3, max = 20, message="name must be between 3 and 20 characters")
	private String name;
	
	@Email(message = "invalid email format")
	@NotBlank(message = "email is required")
	private String email;
	
	@NotNull(message = "salary should not be null")
	@Positive(message = "salary must be positive")
	private Double salary;
	
	@NotNull(message = "departmentId should not be null")
	private Long departmentId;
	
	
	 
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Double getSalary() {
		return salary;
	}
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	public Long getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}
}
