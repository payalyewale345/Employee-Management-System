package com.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ems.DTO.DepartmentDTO;
import com.ems.entity_model.Department;
import com.ems.repository.DepartmentRepository;

//import jakarta.transaction.Transactional;

import com.ems.exception.*;

@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService
{
	@Autowired
	private DepartmentRepository deptRepo;

	@Override
	public Department save(Department dept) {
		
		return deptRepo.save(dept);
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@Override
	public Department getDeptById(Long id) {
	
		return deptRepo.findByDepartmentId(id).orElseThrow(() ->new ResourceNotFoundException("department not found with id:" +id));
	}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@Override
	public List<Department> getAll() {
		
		return deptRepo.findAll();
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@Override
	public List<Department> getDeptByName(String name) {
		
		return deptRepo.findByDepartmentName(name);
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@Override
	public Department getDeptByIdAndName(Long id, String name) {
	
		return deptRepo.findByDepartmentIdAndDepartmentName(id,name).orElseThrow(()-> new ResourceNotFoundException("departemt not found "));

	}

	@PreAuthorize("hasRole('ADMIN')")
	@Override
	public void deleteDepartment(Long id)
	{
		deptRepo.deleteById(id);
		
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@Override
	public Department updateDepartment(Long id, DepartmentDTO dto) {
		
		Department existingdept = deptRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("department not found"));
		
		 existingdept.setDepartmentName(dto.getDepartmentName());
		 
		 return deptRepo.save(existingdept);
				
		
		
	}
	
	
	
}
