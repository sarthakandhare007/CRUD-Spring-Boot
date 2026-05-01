package com.example.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity  //ORM-will define the table
public class Employee {
	//primary key
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)	 //auto_increment
 private int id;
	@Column
 private String name,department;
	@Column
 private int salary;
	
 public int getId() {
	return id;
 }
 public void setId(int id) {
	this.id = id;
 }
 public String getName() {
	return name;
 }
 public void setName(String name) {
	this.name = name;
 }
 public String getDepartment() {
	return department;
 }
 public void setDepartment(String department) {
	this.department = department;
 }
 public int getSalary() {
	return salary;
 }
 public void setSalary(int salary) {
	this.salary = salary;
 }
 @Override
 public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
 }

 
}
