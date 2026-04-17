package com.spantag.crud.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spantag.crud.model.Employee;
import com.spantag.crud.repository.EmployeeRepository;

import jakarta.persistence.Id;

//record Employee(@Id Long id,String firstName,String surName) {}

@RestController 
@RequestMapping ("emp")
public class EmployeeController {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	@PostMapping("save") 
	public String saveEmp(@RequestBody Employee employee) {
		employeeRepository.save(employee);
		System.out.println(employee);
		return "saves successfully";
		
	}
	@DeleteMapping("delete/{id}")
	public String deleteEmp(@PathVariable Long id) {
		employeeRepository.deleteById(id);
		System.out.println(id);
		return "deleted successfully";
		
	}
	@DeleteMapping("delete")
	public String delete() {
		employeeRepository.deleteAll();
		return "deleted successfully";
		
	}
	
	@GetMapping("read") 
	public Iterable<Employee> readEmp() {
		return employeeRepository.findAll();
	
		
	}
	@GetMapping("read/{id}")
	public Employee readbyid(@PathVariable Long id){
		return employeeRepository.findById(id).get();
	}
	
	
	
	@PutMapping("update")
	public Employee update(@RequestBody Employee employee) {
		employeeRepository.save(employee);//it CREATES/REPLACES COMPLETE row if 'id' exists
		return employee;
	}


	//@PostMapping("patch")
	@PostMapping(value = "patch", consumes = "application/json")
	public Employee patching(@RequestBody Employee employee) {
		System.out.println(employee);
		Employee dbEmployee = employeeRepository.findById(employee.getId()).get();//Optional class's get()

		if((employee.getFirstName() != null )||employee.getFirstName()!=dbEmployee.getFirstName()) {//i am sending firstName from front end (if not null)
			dbEmployee.setFirstName(employee.getFirstName());
		}
		if(employee.getSurName() != null ) {
			dbEmployee.setSurName(employee.getSurName());
		}
				employeeRepository.save(dbEmployee);
		return dbEmployee;
	}

	
	

}