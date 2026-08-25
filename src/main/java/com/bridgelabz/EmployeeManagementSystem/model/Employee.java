package com.bridgelabz.EmployeeManagementSystem.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

//Employee entity
@Entity(name="EmployeeSystem")
@Table(name = "employees") //mapped to employees table in postgresql.
@Data
@Setter
@Getter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 50 characters")
    @Column(name = "employee_name")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(name = "email", unique = true)
    private String email;

    @NotBlank(message = "Department is required")
    @Column(name = "department")
    private String department;

    @Positive(message = "Salary must be greater than zero")
    @Column(name = "salary")
    private Long salary;
}
