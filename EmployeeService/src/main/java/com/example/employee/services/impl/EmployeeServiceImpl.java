package com.example.employee.services.impl;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import com.example.employee.dto.EmployeeDTO;
import com.example.employee.entities.Employee;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.services.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {
		
		Employee empDto = mapFromDto(employeeDTO);
		employeeRepository.save(empDto);
		return employeeDTO;
	}

	private Employee mapFromDto(EmployeeDTO empDTO) {
		Employee employee = new Employee();
		employee.setActive(empDTO.isActive());
		employee.setAge(empDTO.getAge());
		employee.setDateOfJoining(empDTO.getDateOfJoining());
		employee.setEmail(empDTO.getEmail());
		employee.setName(empDTO.getName());
		return employee;
	}

	@Override
	public List<EmployeeDTO> getAllEmployee() {
		
		List<Employee> response = employeeRepository.findAll();
		return response.stream().map(emp -> mapToDto(emp)).collect(Collectors.toList());
	}

	@Override
	public EmployeeDTO getEmployeeById(Long id) {
		Employee employee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));
//		EmployeeDTO responseDto = mapToDto(employee);
		EmployeeDTO responseDto = modelMapper.map(employee, EmployeeDTO.class);
		return responseDto;
	}

	private EmployeeDTO mapToDto(Employee emp) {
		EmployeeDTO employeeDTO = new EmployeeDTO();
		employeeDTO.setId(emp.getId());
		employeeDTO.setActive(emp.isActive());
		employeeDTO.setAge(emp.getAge());
		employeeDTO.setDateOfJoining(emp.getDateOfJoining());
		employeeDTO.setEmail(emp.getEmail());
		employeeDTO.setName(emp.getName());
		return employeeDTO;
	}

	@Override
	public List<EmployeeDTO> findEmployeeByName(String name) {
		List<Employee> response = employeeRepository.findByName(name);
		return response.stream().map(emp -> mapToDto(emp)).collect(Collectors.toList());

	}

	@Override
	public EmployeeDTO updateEmployeeById(EmployeeDTO employeeDTO, Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Employee", "id", employeeId));
		Employee request = modelMapper.map(employeeDTO, Employee.class);
		request.setId(employee.getId());
		Employee response = employeeRepository.save(request);
		return modelMapper.map(response, EmployeeDTO.class);
	}

	@Override
	public String deleteEmployeeById(Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Employee", "id", employeeId));
		employeeRepository.deleteById(employee.getId());
		return "Employee with id "+employeeId+" is deleted successfully";
	}

	@Override
	public EmployeeDTO updateEmployeePartial(Map<String, Object> update, Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Employee", "id", employeeId));
		update.forEach((field,value) -> {
			Field fieldToBeUpdated = ReflectionUtils.findRequiredField(Employee.class, field);
			fieldToBeUpdated.setAccessible(true);
			ReflectionUtils.setField(fieldToBeUpdated, employee, value);
		});
		
		employeeRepository.save(employee);
		
		return modelMapper.map(employee, EmployeeDTO.class);
	}

}
