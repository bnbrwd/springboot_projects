package com.example.employee.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.dto.EmployeeDTO;
import com.example.employee.services.EmployeeService;

import jakarta.validation.Valid;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	
//	@GetMapping("/{employeeId}")
//	public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long employeeId){
//		return new ResponseEntity<EmployeeDTO>(new EmployeeDTO("Narayan","bnbrwd@gmail.com",27,LocalDate.of(2025, 10, 16),true), HttpStatus.OK);
//	//	return new ResponseEntity<EmployeeDTO>(new EmployeeDTO(), HttpStatus.OK);
//	}
//	
//	@GetMapping("/")
//	public ResponseEntity<EmployeeDTO> getEmployeeByIds(@RequestParam Long employeeId){
//		return new ResponseEntity<EmployeeDTO>(new EmployeeDTO(employeeId,"Narayan","bnbrwd@gmail.com",27,LocalDate.of(2025, 10, 16),true), HttpStatus.OK);
//	//	return new ResponseEntity<EmployeeDTO>(new EmployeeDTO(), HttpStatus.OK);
//	}
	
//	@GetMapping("/")
//	public ResponseEntity<EmployeeDTO> getEmployeeById12(@RequestParam(required = false,name = "employeeId") Long empId){
//		return new ResponseEntity<EmployeeDTO>(new EmployeeDTO(), HttpStatus.OK);
//	}
	
//	@GetMapping("/{employeeId1}")
//	public ResponseEntity<EmployeeDTO> getEmployeeById1(@PathVariable(name = "employeeId1") Long empId){
//		return new ResponseEntity<EmployeeDTO>(new EmployeeDTO(empId,"Narayan","bnbrwd@gmail.com",27,LocalDate.of(2025, 10, 16),true), HttpStatus.OK);
//
//	}
	
	@GetMapping("/{employeeId}")
	public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long employeeId){
		EmployeeDTO response = employeeService.getEmployeeById(employeeId);
		return new ResponseEntity<EmployeeDTO>(response, HttpStatus.OK);
	}
	
	@GetMapping("/getAllEmployee")
	ResponseEntity<List<EmployeeDTO>> getAllEmployee(){
		List<EmployeeDTO> response = employeeService.getAllEmployee();
		return new ResponseEntity<List<EmployeeDTO>>(response, HttpStatus.OK);
	}
	
	@GetMapping("/employeeByName")
	public ResponseEntity<List<EmployeeDTO>> getEmployeeByName(@RequestParam(required = true,name = "name") String empName){
		List<EmployeeDTO> response = employeeService.findEmployeeByName(empName);
		return new ResponseEntity<List<EmployeeDTO>>(response, HttpStatus.OK);
	}
	
	
	@PostMapping("/addEmployee")
	public ResponseEntity<EmployeeDTO> addEmployee(@RequestBody @Valid EmployeeDTO employeeDTO) {
		EmployeeDTO response = employeeService.addEmployee(employeeDTO);
		return new ResponseEntity<EmployeeDTO>(response, HttpStatus.CREATED);
	}
	
	@PutMapping("/updateEmployeeById/{employeeId}")
	public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody EmployeeDTO employeeDTO,@PathVariable Long employeeId) {
		EmployeeDTO response = employeeService.updateEmployeeById(employeeDTO,employeeId);
		return new ResponseEntity<EmployeeDTO>(response, HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteById/{employeeId}")
	public ResponseEntity<String> deleteEmployeeById(@PathVariable Long employeeId){
		String response = employeeService.deleteEmployeeById(employeeId);
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}
	
	@PatchMapping("/updateEmployeePartial/{employeeId}")
	public ResponseEntity<EmployeeDTO> updateEmployeePartial(@RequestBody Map<String, Object> update,@PathVariable Long employeeId) {
		EmployeeDTO response = employeeService.updateEmployeePartial(update,employeeId);
		return new ResponseEntity<EmployeeDTO>(response, HttpStatus.OK);
	}
}
