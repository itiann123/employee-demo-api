package com.example.demo.mapper;

import com.example.demo.dto.CreateEmployeeRequest;
import com.example.demo.dto.CreateEmployeeResponse;
import com.example.demo.model.Employee;

public final class EmployeeMapper {

    private EmployeeMapper() {
    }

    public static Employee toEmployee(CreateEmployeeRequest request) {
        Employee employee = new Employee();
        employee.setTitle(request.getTitle());
        employee.setFirstName(request.getFirstName());
        employee.setSurname(request.getSurname());
        employee.setDob(request.getDob());
        employee.setGender(request.getGender());
        employee.setEmail(request.getEmail());
        employee.setAddress(request.getAddress());
        return employee;
    }

    public static CreateEmployeeResponse toCreateEmployeeResponse(Employee employee) {
        CreateEmployeeResponse response = new CreateEmployeeResponse();
        response.setEmployeeNo(employee.getEmployeeNo());
        response.setTitle(employee.getTitle());
        response.setFirstName(employee.getFirstName());
        response.setSurname(employee.getSurname());
        response.setDob(employee.getDob());
        response.setGender(employee.getGender());
        response.setEmail(employee.getEmail());
        response.setAddress(employee.getAddress());
        return response;
    }
}

