package com.example.data_layer.DTO.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CustomerRequest {

    private Long id;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Phone number is required")
    @Size(min = 11, max = 13, message = "Phone number minimal 11 characters")
    private String phoneNumber;

    @NotBlank(message = "email is required")
    @Email
    private String email;

    public CustomerRequest(Long id, @NotBlank(message = "Full name is required") String fullName,
            @NotBlank(message = "Phone number is required") @Size(min = 11, max = 13, message = "Phone number minimal 11 characters") String phoneNumber,
            @NotBlank(message = "email is required") @Email String email) {
        this.id = id;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public CustomerRequest() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    
}