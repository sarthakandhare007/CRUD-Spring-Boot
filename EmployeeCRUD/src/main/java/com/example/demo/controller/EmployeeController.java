package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.EmployeeCrudApplication;
import com.example.demo.models.Employee;
import com.example.demo.services.EmployeeService;


@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
		private EmployeeService employeeService;

    EmployeeController(EmployeeCrudApplication employeeCrudApplication) {
    }
	
//	@GetMapping("/employees")
//	public List<Employee>getAllEmployees(){
//		List<Employee>allEmployees=employeeService.getAllEmployees();
//		return allEmployees;
//		
//			
//	}
    //better way
    @GetMapping("") //employees -GET
	public ResponseEntity<?>getAllEmployees(){
		List<Employee>allEmployees=employeeService.getAllEmployees();
		return new ResponseEntity<>(allEmployees,HttpStatus.OK);
		
			
	}
	
//	@PostMapping("/employees")   
//	public Employee addEmployee(@RequestBody  Employee employee) {
////		System.out.println(employee); //toString
//		Employee dbEmployee=employeeService.addEmployee(employee);
//		return dbEmployee;
//	}
    
    @PostMapping("")   
	public ResponseEntity<?> addEmployee(@RequestBody  Employee employee) {
//		System.out.println(employee); //toString
		Employee dbEmployee=employeeService.addEmployee(employee);
		return new ResponseEntity<>(dbEmployee,HttpStatus.CREATED);
	}
    
	
//	localhost:8080/employees/2 -get by id
//	@GetMapping("/employees/{id}")
//	public Employee getEmployeeById(@PathVariable("id")int id) {
//		System.out.println(id);
//		Employee employee=employeeService.getEmployeeById(id);
//		return employee;
//	}
    
    @GetMapping("/{id}") 
	public ResponseEntity<?> getEmployeeById(@PathVariable("id")int id) {
		System.out.println(id);
		Employee employee=employeeService.getEmployeeById(id);
		return new  ResponseEntity<>(employee,HttpStatus.OK);
	}
    
    //localhost:8080/employees?id=2- delete by id
    @DeleteMapping("")
    public ResponseEntity<?>deleteEmployeeById(@RequestParam("id")int id){
    	System.out.println("recived id:"+id);
    	employeeService.deleteEmployeeById(id);
    	return new ResponseEntity<>("Deleated SuccessFully!!",HttpStatus.OK);
    }
    
    
    //localhost:8080/employees/1-  PUT{...}-UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployeeById(@PathVariable int id,@RequestBody Employee employee){
    	employee.setId(id);
    	Employee updateEmployee=employeeService.updateEmployeeById(employee);
    	return new ResponseEntity<>(updateEmployee,HttpStatus.OK);
    }
    
    

}
