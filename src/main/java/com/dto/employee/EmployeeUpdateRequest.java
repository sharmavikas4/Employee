package com.dto.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Updating Existing Employee Salary and Designation Request Body")
public record EmployeeUpdateRequest(
		
		@Schema(description = "Salary of the Employee",example = "100000",requiredMode = RequiredMode.REQUIRED)
		@Min(value = 25000,message = "Employee Salary must be atleast 25000")
		int salary,
		
		@Schema(description = "Designation of the Employee",example = "Senior Software Developer",requiredMode = RequiredMode.REQUIRED)
		@NotBlank(message = "Employee Designation must not be null or only white spaces")
		@Pattern(regexp = "[A-Za-z ]+",message = "Employee Designation must contain only alphabets and spaces")
		String designation
){}
