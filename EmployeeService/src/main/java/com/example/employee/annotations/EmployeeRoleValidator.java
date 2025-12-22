package com.example.employee.annotations;

import java.util.List;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

//defined validation interface and validated data type
public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRoleValidation, String> {

	@Override
	public boolean isValid(String inputRole, ConstraintValidatorContext context) {
		// TODO Auto-generated method stub
		List<String> roles = List.of("USER","ADMIN");
		return roles.contains(inputRole);
	}

}
