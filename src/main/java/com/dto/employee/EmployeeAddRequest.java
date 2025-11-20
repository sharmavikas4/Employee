package com.dto.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Adding New Employee Request Body")
public record EmployeeAddRequest(
		
		@Schema(description = "Name of the Employee",example = "Vikas Sharma",requiredMode = RequiredMode.REQUIRED)
		@NotBlank(message = "Employee Name must not be null or only white spaces")
		@Pattern(regexp = "[A-Za-z ]+",message = "Employee Name must contain only alphabets and spaces")
		String name,
		
		@Schema(description = "Age of the Employee",example = "23",requiredMode = RequiredMode.REQUIRED)
		@Min(value = 18,message = "Employee Age must be atleast 18 years")
		@Max(value = 60,message = "Employee Age must not be more than 60 years")
		int age,
		
		@Schema(description = "Salary of the Employee",example = "50000",requiredMode = RequiredMode.REQUIRED)
		@Min(value = 25000,message = "Employee Salary must be atleast 25000")
		int salary,
		
		@Schema(description = "Designation of the Employee",example = "Software Developer",requiredMode = RequiredMode.REQUIRED)
		@NotBlank(message = "Employee Designation must not be null or only white spaces")
		@Pattern(regexp = "[A-Za-z ]+",message = "Employee Designation must contain only alphabets and spaces")
		String designation
){}
