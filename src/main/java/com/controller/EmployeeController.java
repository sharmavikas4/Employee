package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.employee.EmployeeAddRequest;
import com.dto.employee.EmployeeUpdateRequest;
import com.model.Employee;
import com.service.impl.EmployeeService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@Validated
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployees(){
		List<Employee> employees = employeeService.getAllEmployees();
		return ResponseEntity.ok(employees);
	}
	
	@PostMapping
	public ResponseEntity<Employee> addNewEmployee(@Valid @RequestBody EmployeeAddRequest employeeAddRequest){
		Employee employee = employeeService.addNewEmployee(employeeAddRequest);
		return new ResponseEntity<>(employee,HttpStatus.CREATED);
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<Employee> getEmployeeById(
			@PathVariable
			@Positive(message = "Employee ID must be positive non-zero value")
			int id
	){
		Employee employee = employeeService.getEmployeeById(id);
		return ResponseEntity.ok(employee);
	}
	
	@PutMapping("/id/{id}")
	public ResponseEntity<Employee> updateEmployee(
			@PathVariable
			@Positive(message = "Employee ID must be positive non-zero value")
			int id,
			
			@Valid
			@RequestBody
			EmployeeUpdateRequest employeeUpdateRequest
	){
		Employee employee = employeeService.updateEmployee(id, employeeUpdateRequest);
		return ResponseEntity.ok(employee);
	}
	
	@DeleteMapping("/id/{id}")
	public ResponseEntity<Employee> deleteEmployee(
			@PathVariable
			@Positive(message = "Employee ID must be positive non-zero value")
			int id
	){
		Employee employee = employeeService.deleteEmployeeById(id);
		return ResponseEntity.ok(employee);
	}
}
