package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.models.Employee;
import com.example.demo.repositories.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	public List<Employee> getAllEmployees(){
		List<Employee>allEmployees=employeeRepository.findAll();
		return allEmployees;
		
	}
	public Employee addEmployee(Employee employee) {
		Employee dbEmployee=employeeRepository.save(employee);
		return dbEmployee;
		
	}
	
	public Employee getEmployeeById(int id) {
		Employee employee =employeeRepository.findById(id)
				.orElseThrow(()-> new ResponseStatusException(HttpStatus.BAD_REQUEST,"Employee is invalid"));
		return employee;
	}
	
	public void deleteEmployeeById(int id) {
		getEmployeeById(id);
		employeeRepository.deleteById(id);
	}
	
	public Employee updateEmployeeById(Employee employee) {
		//check if the employee id is valid 
		getEmployeeById(employee.getId());
		Employee upEmployee=employeeRepository.save(employee);
		return upEmployee;
	}

}
