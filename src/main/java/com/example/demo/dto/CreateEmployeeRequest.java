package com.example.demo.dto;

import com.example.demo.model.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateEmployeeRequest {
    private String title;
    private String firstName;
    private String surname;
    private LocalDate dob;
    private Gender gender;
    private String email;
    private String address;
}
