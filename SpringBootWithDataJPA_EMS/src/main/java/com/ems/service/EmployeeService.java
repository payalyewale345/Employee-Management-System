package com.ems.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.ems.DTO.EmployeeDTO;
import com.ems.entity_model.*;

public interface EmployeeService
{
	Employee addEmployee(EmployeeDTO dto);

	Employee createEmployee(Employee emp);
	
	Employee getEmployeeById(Long id);
	
	List<Employee> getAllEmployees();
	
	Employee updateEmployee(Long id,EmployeeDTO dto);
	
	void deleteEmployee(Long id);
	
	List<Employee> getEmployeesByDept(String deptName);
	
	Page<Employee> getSortedEmployees(int page,int size,String sortBy,String direction);
	
	Page<Employee> getSortedEmployeesMultiple(int page, int size,String[] sort,String[] dir);
}
