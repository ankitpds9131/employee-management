package com.sahu.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.sahu.dto.EmployeeDTO;
import com.sahu.entity.Employee;

@Component
public class EmployeeMapper {

	public EmployeeDTO convertToDto(Employee employee) {
		
		EmployeeDTO dto = EmployeeDTO.builder()
                .empNo(employee.getEmpNo())
                .commission(employee.getCommission())
                .deptNo(employee.getDeptNo())
                .empName(employee.getEmpName())
                .hireDate(employee.getHireDate())
                .job(employee.getJob())
                .mgrId(employee.getMgrId())
                .salary(employee.getSalary())
                .status(employee.getStatus())
                .build();
		return dto;
		
	}
	
	public Employee convertToEntity(EmployeeDTO dto) {
		return Employee.builder()
                .empNo(dto.getEmpNo())
                .commission(dto.getCommission())
                .deptNo(dto.getDeptNo())
                .empName(dto.getEmpName())
                .hireDate(dto.getHireDate())
                .job(dto.getJob())
                .mgrId(dto.getMgrId())
                .salary(dto.getSalary())
                .status(dto.getStatus())
                .build();
	} 
	
	
	public List<EmployeeDTO> convertToDtos (List<Employee> entities){
		return entities.stream().map(this::convertToDto).collect(Collectors.toList());
	}
	
}
