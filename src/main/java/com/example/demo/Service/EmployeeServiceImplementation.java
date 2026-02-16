package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entiry.Employee;
import com.example.demo.Repository.EmployeeeRepository;

@Service
public class EmployeeServiceImplementation implements EmployeeService {

    @Autowired
    EmployeeeRepository employeeRepo;

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public List<Employee> fetchAllEmployee() {
        return employeeRepo.findAll();
    }

    @Override
    public Employee fetchEmployeeById(int id) {
        return employeeRepo.findById(id).orElse(null);
    }

    @Override
    public Employee updateEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public String deleteEmployee(int id) {
        employeeRepo.deleteById(id);
        return "DELETE SUCCESSFULLY";
    }
}
