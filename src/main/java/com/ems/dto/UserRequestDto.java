package com.ems.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class UserRequestDto {

    //@NotNull
    @NotBlank(message = "name is mandatory")
    @Size(min = 2, message = "name should be at least 2 character")
    private String name;

    @Email(message = "enter valid email")
    private String email;

    @Size(min = 10, max = 10, message = "mobile number should be 10 digit")
    private String mobile;

    @FutureOrPresent(message = "appointment date must be present or future")
    private LocalDate appointmentDate;

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
