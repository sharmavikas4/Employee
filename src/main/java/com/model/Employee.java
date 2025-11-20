package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	@NotBlank(message = "Employee Name must not be null or only white spaces")
	@Pattern(regexp = "[A-Za-z ]+",message = "Employee Name must contain only alphabets and spaces")
	private String name;
	
	@Min(value = 18,message = "Employee Age must be atleast 18 years")
	@Max(value = 60,message = "Employee Age must not be more than 60 years")
	private int age;
	
	@Min(value = 25000,message = "Employee Salary must be atleast 25000")
	private int salary;
	
	@NotBlank(message = "Employee Designation must not be null or only white spaces")
	@Pattern(regexp = "[A-Za-z ]+",message = "Employee Designation must contain only alphabets and spaces")
	private String designation;
}
