package com.service;

import java.util.List;

import com.dto.employee.EmployeeAddRequest;
import com.dto.employee.EmployeeUpdateRequest;
import com.model.Employee;

public interface EmployeeServiceInterface {
	
	List<Employee> getAllEmployees();
	
	Employee addNewEmployee(EmployeeAddRequest employeeAddRequest);
	
	Employee getEmployeeById(int id);
	
	Employee updateEmployee(int id,EmployeeUpdateRequest employeeUpdateRequest);
	
	Employee deleteEmployeeById(int id);
}
