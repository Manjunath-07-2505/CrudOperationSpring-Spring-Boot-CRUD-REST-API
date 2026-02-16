package com.example.demo.Service;

import java.util.List;

import com.example.demo.Entiry.Employee;


public interface EmployeeService {
	public Employee createEmployee(Employee employee);
	public List<Employee> fetchAllEmployee();
	public Employee fetchEmployeeById(int id);
	public Employee updateEmployee(Employee employee);
	public String deleteEmployee(int id);
}
