package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entiry.Employee;
import com.example.demo.Service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
	@Autowired
	EmployeeService service;
	
	
	@PostMapping("/postemp")
	public Employee createEmployee(@RequestBody Employee employeee) {
		return service.createEmployee(employeee);
	}
	
	@GetMapping("/employees")
	public List<Employee> fetchAllEmployee() {
		return service.fetchAllEmployee();
	}
	
	@GetMapping("/employee/{id}")
	public Employee fetchEmployeeById(@PathVariable int id) {
		return service.fetchEmployeeById(id);
	}
	
	@PutMapping("/updateemp")
	public Employee updateEmployee(@RequestBody Employee employeee) {
		return service.updateEmployee(employeee);
	}
	
	@DeleteMapping("/delemp/{id}")
	public String deleteEmployee(@PathVariable int id) {
		return service.deleteEmployee(id);
	}
}
