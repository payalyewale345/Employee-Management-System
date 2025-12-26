package com.ems.service;

import java.util.List;

import com.ems.DTO.DepartmentDTO;
import com.ems.entity_model.Department;

public interface DepartmentService 
{
	
	    Department save(Department dept);
	    
	    void deleteDepartment(Long id);
	    
	    Department updateDepartment(Long id, DepartmentDTO dto);
	    
	    Department getDeptById(Long id);
	    
	    List<Department> getAll();
	    
	    List<Department> getDeptByName(String name);
	    
	    Department getDeptByIdAndName(Long id, String name);
	

}
