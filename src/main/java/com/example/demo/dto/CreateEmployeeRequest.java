package com.example.demo.dto;

import com.example.demo.model.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateEmployeeRequest {
    @NotNull
    private String title;
    @NotNull
    private String firstName;
    @NotNull
    private String surname;
    @NotNull
    @Past(message = "Date of birth must be in the past")
    private LocalDate dob;
    @NotNull
    private Gender gender;
    @NotNull
    @Email(message = "Invalid email format")
    private String email;
    @NotNull
    private String address;
}
