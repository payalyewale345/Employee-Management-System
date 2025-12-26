package com.ems.service;

import java.util.List;
import java.util.stream.IntStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ems.repository.*;
import com.ems.DTO.EmployeeDTO;
import com.ems.entity_model.Department;
import com.ems.entity_model.Employee;
import com.ems.exception.ResourceNotFoundException;
import org.springframework.data.domain.Pageable;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService
{
	@Autowired
	private EmployeeRepository repo;
	@Autowired
	private DepartmentRepository deptRepo;
	
	@PreAuthorize("hasRole('ADMIN')")
	public Employee addEmployee(EmployeeDTO dto) 
	{

		Department dept = deptRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id:" + dto.getDepartmentId()));
        	
			Employee emp = new Employee();
	        emp.setName(dto.getName());
	        emp.setEmail(dto.getEmail());
	        emp.setSalary(dto.getSalary());
	        emp.setDepartmentd(dept);

        
       return repo.save(emp);
    }
	
	@Override
	public Employee createEmployee(Employee emp)
	{
		return repo.save(emp);
		
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@Override
	public Employee getEmployeeById(Long id)
	{
	
		return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id:" + id));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@Override
	public List<Employee> getAllEmployees() 
	{
		
		return repo.findAll();
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@Override
	public Employee updateEmployee(Long id, EmployeeDTO dto) {

	    Employee existing = repo.findById(id)
	        .orElseThrow(() ->
	            new ResourceNotFoundException("Employee not found with id: " + id)
	        );

	    Department dept = deptRepo.findById(dto.getDepartmentId())
	        .orElseThrow(() ->
	            new ResourceNotFoundException(
	                "Department not found with id: " + dto.getDepartmentId()
	            )
	        );

	    existing.setName(dto.getName());
	    existing.setEmail(dto.getEmail());
	    existing.setSalary(dto.getSalary());
	    existing.setDepartmentd(dept);

	    return repo.save(existing);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@Override
	public List<Employee> getEmployeesByDept(String deptName)
	{
		return repo.findByDepartmentName(deptName);
	
	}

	
	@Override
	public Page<Employee> getSortedEmployees(int page, int size, String sortBy, String direction) 
	{
	
		 Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		 Pageable pageable = PageRequest.of(page, size,sort);
		 return repo.findAll(pageable);
	}

	@Override
	public Page<Employee> getSortedEmployeesMultiple(int page, int size, String[] sort, String[] dir)
	{
		
		Sort sortobj = Sort.by(IntStream.range(0, sort.length)
				.mapToObj(i -> dir[i].equalsIgnoreCase("asc") 
				? Sort.Order.asc(sort[i]) 
				 : Sort.Order.desc(sort[i])).toList());
		
		 Pageable pageable = PageRequest.of(page, size,sortobj);
		 return repo.findAll(pageable);
		 
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@Override
	public void deleteEmployee(Long id)
	{
		 repo.deleteById(id);
	}

	
	
}
