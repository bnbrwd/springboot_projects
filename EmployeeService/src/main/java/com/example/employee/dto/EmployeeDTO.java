package com.example.employee.dto;

import java.time.LocalDate;

import com.example.employee.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
	
	private Long id;
	@NotEmpty(message = "Filed cann't be empty")
	@NotNull(message = "Required filed in Employee : name")
	@Size(min = 2,max = 30, message = "Name cann't be greater than 30 Charaters")
	private String name;
	
	@Email(message = "Email should be valid email")
	private String email;
	
	@NotNull(message = "This filed can't be empty")
	@Max(value = 60, message = "Age can't be grater than 60")
	@Min(value = 18, message = "Age can't be less than 18")
	private Integer age;
	
	@NotBlank(message = "Role must be required")
	//@Pattern(regexp = "^(ADMIN|USER)$",message = "Role can be either USER or ADMIN")
	@EmployeeRoleValidation    //custom validation
	private String role;
	
	@NotNull(message = "Salary should n't be null")
	@Positive(message = "Salary should be positive")
	private double salary;
	
	@PastOrPresent(message = "Date of joinig can't be in future")
	private LocalDate dateOfJoining;
	
	@JsonProperty("isActive")
	private boolean isActive;
	
}
