package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entiry.Employee;

public interface EmployeeeRepository extends JpaRepository<Employee,Integer>{

}
