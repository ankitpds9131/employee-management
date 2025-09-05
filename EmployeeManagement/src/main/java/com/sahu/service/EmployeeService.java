package com.sahu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sahu.dto.EmployeeDTO;
import com.sahu.entity.Employee;
import com.sahu.mapper.EmployeeMapper;
import com.sahu.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository repository;

	@Autowired
	private EmployeeMapper mapper;

	public EmployeeDTO fetchEmployee(Long empId) {
		Employee byEmpNo = repository.findByEmpNo(empId);
		EmployeeDTO convertToDto = mapper.convertToDto(byEmpNo);
		return convertToDto;

	}
	
	public List<EmployeeDTO> findAll(){
		List<Employee> all = repository.findAll();
		return mapper.convertToDtos(all);
	}

}
