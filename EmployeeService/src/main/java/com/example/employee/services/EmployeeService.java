package com.example.employee.services;

import java.util.List;
import java.util.Map;

import com.example.employee.dto.EmployeeDTO;

public interface EmployeeService {
	
	EmployeeDTO addEmployee(EmployeeDTO employeeDTO);

	List<EmployeeDTO> getAllEmployee();

	EmployeeDTO getEmployeeById(Long id);
	
	List<EmployeeDTO> findEmployeeByName(String name);

	EmployeeDTO updateEmployeeById(EmployeeDTO employeeDTO, Long employeeId);

	String deleteEmployeeById(Long employeeId);

	EmployeeDTO updateEmployeePartial(Map<String, Object> update, Long employeeId);
	
	
	
}
