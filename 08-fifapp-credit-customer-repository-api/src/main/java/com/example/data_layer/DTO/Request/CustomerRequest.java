package com.example.data_layer.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequest {
    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Identity number is required")
    @Size(min = 16, max = 16, message = "Identity number must be 16 characters")
    private String identityNumber;

    @NotBlank(message = "Phone number is required")
    @Size(min = 11, max = 13, message = "Phone number minimal 11 characters")
    private String phoneNumber;
}