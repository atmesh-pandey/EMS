package com.ems.dto;

import java.time.LocalDateTime;

public class ErrorDetails {

    private LocalDateTime timestamp;
    private String message;
    private String path;
    private int status;
    private Object errors; // for validation errors (optional)

    // Constructors
    public ErrorDetails() {}

    public ErrorDetails(LocalDateTime timestamp, String message, String path, int status, Object errors) {
        this.timestamp = timestamp;
        this.message = message;
        this.path = path;
        this.status = status;
        this.errors = errors;
    }

    // Getters & Setters

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Object getErrors() {
        return errors;
    }

    public void setErrors(Object errors) {
        this.errors = errors;
    }
}