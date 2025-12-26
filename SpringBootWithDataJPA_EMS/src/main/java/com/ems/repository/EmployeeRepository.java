package com.ems.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ems.entity_model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>
{
	@Query("SELECT e FROM Employee e WHERE e.departmentd.departmentName = :deptName")
	List<Employee> findByDepartmentName(@Param("deptName") String deptName);

}

