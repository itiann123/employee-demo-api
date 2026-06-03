package com.example.demo.dto;

import com.example.demo.model.Employee;
import com.example.demo.model.Gender;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEmployeeResponse {
    private String employeeNo;
    private String title;
    private String firstName;
    private String surname;
    private LocalDate dob;
    private Gender gender;
    private String email;
    private String address;
}
