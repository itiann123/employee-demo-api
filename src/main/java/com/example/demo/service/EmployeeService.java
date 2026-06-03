package com.example.demo.service;

import com.example.demo.dao.EmployeeDAO;
import com.example.demo.dto.CreateEmployeeRequest;
import com.example.demo.dto.CreateEmployeeResponse;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private EmployeeDAO employeeDAO;

    public EmployeeService(EmployeeDAO employeeDAO){
        this.employeeDAO = employeeDAO;
    }

    public CreateEmployeeResponse createEmployee(CreateEmployeeRequest request) {
        var emailExists = employeeDAO.findEmployeeByEmail(request.getEmail());
        if(emailExists){
            throw new IllegalArgumentException("Email already exists");
        }

        var employeeResponse = EmployeeMapper.toCreateEmployeeResponse(
                employeeDAO.saveEmployee(EmployeeMapper.toEmployee(request))
        );

        return employeeResponse;
    }
}
