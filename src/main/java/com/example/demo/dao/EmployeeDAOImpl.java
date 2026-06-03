package com.example.demo.dao;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeDAOImpl implements EmployeeDAO {

    EmployeeRepository employeeRepository;

    public EmployeeDAOImpl(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee saveEmployee(Employee employee){
        employeeRepository.save(employee);
        return employee;
    }

    @Override
    public boolean findEmployeeByEmail(String email){
        return employeeRepository.existsByEmail(email);
    }
}

