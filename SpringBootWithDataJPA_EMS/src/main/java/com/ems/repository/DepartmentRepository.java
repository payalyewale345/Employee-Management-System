package com.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ems.entity_model.Department;
import java.util.List;
import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> 
{
	Optional<Department> findByDepartmentId(Long departmentId);

	List<Department> findByDepartmentName(String departmentName);
	
	Optional<Department> findByDepartmentIdAndDepartmentName(Long departmentId, String departmentName);

}
