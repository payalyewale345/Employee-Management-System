package com.ems.entity_model;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
 
@Entity
public class Department 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column
	private Long departmentId;
	
	@Column(nullable = false, unique = true)
	private String departmentName;
	
	 @OneToMany(mappedBy = "departmentd", cascade = CascadeType.ALL)
	 @JsonManagedReference
    private List<Employee> employees;

	 public void setEmployees(List<Employee> employees)
	 {
	        this.employees = employees;
	 }

	
	
	

	public String getDepartmentName() {
		return departmentName;
	}

	
	public List<Employee> getEmployees()
	{
	  return employees;
	}

	public Long getDepartmentId() {
		return departmentId;
	}





	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}





	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	
	
}
