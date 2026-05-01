package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	//public object save(object) -- INSERT/UPDATE (o-insert/1-update)
	//public List<object>findAll()--SELECT
	//public Optional<object>FindById(int id) --SELECT..WHERE id=___
	//public void deleteById(int id) -- DELETE __WHERE id=___
	
	
	

}
