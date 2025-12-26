package com.ems.controller;

import java.util.List;
import com.ems.DTO.DepartmentDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ems.service.DepartmentService;
import jakarta.validation.Valid;
import com.ems.entity_model.*;

@RestController
@RequestMapping("/api/departments")
@Validated
public class DepartmentController
{
	
	
	@Autowired
	private DepartmentService service;
	
	@Autowired
	private ModelMapper mapper;
	
	@PostMapping("/add")
	public ResponseEntity<Department> addDept(@Valid @RequestBody DepartmentDTO dto)
    {
		 Department dept = mapper.map(dto, Department.class);
		 
	       return ResponseEntity.ok(service.save(dept));
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAll()
    {
        return ResponseEntity.ok(service.getAll());
    }
    
    @GetMapping("/id/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id)
    {
    	return ResponseEntity.ok(service.getDeptById(id));
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Department>> getByName(@PathVariable String name)
    {
    	return ResponseEntity.ok(service.getDeptByName(name));
    }
    
    @GetMapping("/{id}/{name}")
	public ResponseEntity<Department> getByIdName(@PathVariable Long id, @PathVariable String name)
	{
    	return ResponseEntity.ok(service.getDeptByIdAndName(id, name));
	}
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id)
    {
    	
    			service.deleteDepartment(id);
    			return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id,
    		@RequestBody DepartmentDTO dto)
    {
    	return ResponseEntity.ok(service.updateDepartment(id,dto));
    }
    
   
}
