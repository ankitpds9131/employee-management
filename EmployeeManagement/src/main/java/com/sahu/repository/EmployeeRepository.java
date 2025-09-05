package com.sahu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sahu.entity.Employee;


public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	
	public Employee findByEmpNo(Long empNo);
	
	public List<Employee> findAll();
	
}
