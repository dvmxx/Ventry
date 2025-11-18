package com.ventry.Ventry.application.dto.booking;

import jakarta.validation.constraints.*;

public record CreateCustomerDTO(
        @NotBlank(message = "First name is required")
        @Size(max = 50, message = "First name must be less than 50 characters")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 50, message = "Last name must be less than 50 characters")
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 100, message = "Email must be less than 100 characters")
        String email,

        @NotBlank(message = "Phone number is required")
        @Size(max = 20, message = "Phone number must be less than 20 characters")
        String phone,

        @NotBlank(message = "Address is required")
        @Size(max = 200, message = "Address must be less than 200 characters")
        String address,

        @NotBlank(message = "City is required")
        @Size(max = 100, message = "City must be less than 100 characters")
        String city,

        @NotBlank(message = "State is required")
        @Size(max = 100, message = "State must be less than 100 characters")
        String state,

        @NotBlank(message = "ZIP code is required")
        @Size(max = 20, message = "ZIP code must be less than 20 characters")
        String zip,

        @NotBlank(message = "Country is required")
        @Size(max = 100, message = "Country must be less than 100 characters")
        String country
) {}