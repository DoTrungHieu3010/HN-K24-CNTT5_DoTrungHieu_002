package com.edu.repository;

import com.edu.model.entity.Employee;
import com.edu.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {
    @Autowired
    private EmployeeService employeeService;

    List<Employee> employees;

    public EmployeeRepository() {
        employees = new ArrayList<>();
        employees.add(new Employee("EI01", "Nguyen Van A", "Develop", 300000, null));
    }

    public List<Employee> findAll() {
        return employees;
    }

}
