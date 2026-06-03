package com.example.demo.dao;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface EmployeeDAO{
    Employee saveEmployee(Employee employee);

    boolean findEmployeeByEmail(String email);
}

