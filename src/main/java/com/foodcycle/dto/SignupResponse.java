package com.foodcycle.dto;

public class SignupResponse {

    private String message;
    private Boolean success;
    private String email;

    // Default Constructor
    public SignupResponse() {
    }

    // Parameterized Constructor
    public SignupResponse(String message, Boolean success, String email) {
        this.message = message;
        this.success = success;
        this.email = email;
    }

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "SignupResponse{" +
                "message='" + message + '\'' +
                ", success=" + success +
                ", email='" + email + '\'' +
                '}';
    }
}
