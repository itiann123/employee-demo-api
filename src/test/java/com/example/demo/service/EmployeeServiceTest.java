package com.example.demo.service;

import com.example.demo.dao.EmployeeDAO;
import com.example.demo.dto.CreateEmployeeRequest;
import com.example.demo.dto.CreateEmployeeResponse;
import com.example.demo.model.Employee;
import com.example.demo.model.Gender;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeDAO employeeDAO;

    @InjectMocks
    private EmployeeService employeeService;

    private CreateEmployeeRequest request;
    private Employee savedEmployee;

    @BeforeEach
    void setUp() {
        request = new CreateEmployeeRequest();
        request.setTitle("Mr");
        request.setFirstName("John");
        request.setSurname("Doe");
        request.setDob(LocalDate.of(1990, 5, 15));
        request.setGender(Gender.MALE);
        request.setEmail("john.doe@example.com");
        request.setAddress("123 Main Street");

        savedEmployee = new Employee();
        savedEmployee.setEmployeeNo("generated-uuid");
        savedEmployee.setTitle("Mr");
        savedEmployee.setFirstName("John");
        savedEmployee.setSurname("Doe");
        savedEmployee.setDob(LocalDate.of(1990, 5, 15));
        savedEmployee.setGender(Gender.MALE);
        savedEmployee.setEmail("john.doe@example.com");
        savedEmployee.setAddress("123 Main Street");
    }

    @Test
    void createEmployee_shouldReturnResponse_whenEmailDoesNotExist() {
        when(employeeDAO.findEmployeeByEmail("john.doe@example.com")).thenReturn(false);
        when(employeeDAO.saveEmployee(any(Employee.class))).thenReturn(savedEmployee);

        CreateEmployeeResponse response = employeeService.createEmployee(request);

        assertThat(response).isNotNull();
        assertThat(response.getEmployeeNo()).isEqualTo("generated-uuid");
        assertThat(response.getTitle()).isEqualTo("Mr");
        assertThat(response.getFirstName()).isEqualTo("John");
        assertThat(response.getSurname()).isEqualTo("Doe");
        assertThat(response.getDob()).isEqualTo(LocalDate.of(1990, 5, 15));
        assertThat(response.getGender()).isEqualTo(Gender.MALE);
        assertThat(response.getEmail()).isEqualTo("john.doe@example.com");
        assertThat(response.getAddress()).isEqualTo("123 Main Street");

        verify(employeeDAO).findEmployeeByEmail("john.doe@example.com");
        verify(employeeDAO).saveEmployee(any(Employee.class));
    }

    @Test
    void createEmployee_shouldThrowException_whenEmailAlreadyExists() {
        when(employeeDAO.findEmployeeByEmail("john.doe@example.com")).thenReturn(true);

        assertThatThrownBy(() -> employeeService.createEmployee(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Email already exists");

        verify(employeeDAO).findEmployeeByEmail("john.doe@example.com");
        verify(employeeDAO, never()).saveEmployee(any(Employee.class));
    }
}
