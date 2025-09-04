package com.munycha.employee_management_systems_rest_api.dto;

import java.time.LocalDateTime;

public class ErrorResponse {

    private LocalDateTime timeStamp;
    private String message;
    private String status;

    // Default constructor
    public ErrorResponse() {}

    // All-args constructor
    public ErrorResponse(LocalDateTime timeStamp, String message, String status) {
        this.timeStamp = timeStamp;
        this.message = message;
        this.status = status;
    }

    // Getters and Setters
    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Optional: convenience static factory method
    public static ErrorResponse of(String message, String status) {
        return new ErrorResponse(LocalDateTime.now(), message, status);
    }
}
