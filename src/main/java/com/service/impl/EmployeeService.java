package com.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.employee.EmployeeAddRequest;
import com.dto.employee.EmployeeUpdateRequest;
import com.exception.employee.EmployeeNotFoundException;
import com.model.Employee;
import com.repo.EmployeeRepo;
import com.service.EmployeeServiceInterface;

@Service
public class EmployeeService implements EmployeeServiceInterface {

	@Autowired
	private EmployeeRepo employeeRepo;
	
	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> employees = employeeRepo.findAll();
		if(employees.isEmpty()) {
			throw new EmployeeNotFoundException("No Employee Record found in the database");
		}
		return employees;
	}

	@Override
	public Employee addNewEmployee(EmployeeAddRequest employeeAddRequest) {
		Employee newEmployee = new Employee();
		newEmployee.setName(employeeAddRequest.name());
		newEmployee.setAge(employeeAddRequest.age());
		newEmployee.setSalary(employeeAddRequest.salary());
		newEmployee.setDesignation(employeeAddRequest.designation());
		return employeeRepo.save(newEmployee);
	}

	@Override
	public Employee getEmployeeById(int id) {
		Optional<Employee> employee = employeeRepo.findById(id);
		if(employee.isEmpty()) {
			throw new EmployeeNotFoundException("No Employee Record with ID " + id + " found in the database");
		}
		return employee.get();
	}

	@Override
	public Employee updateEmployee(int id, EmployeeUpdateRequest employeeUpdateRequest) {
		Optional<Employee> found = employeeRepo.findById(id);
		if(found.isEmpty()) {
			throw new EmployeeNotFoundException("No Employee Record with ID " + id + " found in the database");
		}
		Employee employee = found.get();
		employee.setDesignation(employeeUpdateRequest.designation());
		employee.setSalary(employeeUpdateRequest.salary());
		return employeeRepo.save(employee);
	}

	@Override
	public Employee deleteEmployeeById(int id) {
		Optional<Employee> employee = employeeRepo.findById(id);
		if(employee.isEmpty()) {
			throw new EmployeeNotFoundException("No Employee Record with ID " + id + " found in the database");
		}
		employeeRepo.deleteById(id);
		return employee.get();
	}

}
