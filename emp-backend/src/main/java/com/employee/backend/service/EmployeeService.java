package com.employee.backend.service;

import java.util.List;

import com.employee.backend.dto.EmployeeDto;

public interface EmployeeService {
	
	EmployeeDto creatEmployee(EmployeeDto employeeDto);
	
	EmployeeDto getEmployeeById(Long employeeId);
	
	List<EmployeeDto> getAllEmployees();
	
	
	EmployeeDto updateEmployee(Long employeeId,EmployeeDto updatedEmployee);
	
	void deleteEmployee(Long employeeId);

}
