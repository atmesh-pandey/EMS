package com.ems.dto;

import jakarta.validation.constraints.*;

public class EmployeeDTO {

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50)
    private String firstName;

    @Size(max = 50)
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email
    private String email;

    @NotNull(message = "Salary is required")
    @Positive
    private Double salary;

    @NotBlank(message = "Department is required")
    private String department;

    @Pattern(
            regexp = "^[A-Z]{3,5}-\\d{3}$",
            message = "Company code must be like ABC-123"
    )
    private String companyCode;

    // Getters & Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getCompanyCode() { return companyCode; }
    public void setCompanyCode(String companyCode) { this.companyCode = companyCode; }
}