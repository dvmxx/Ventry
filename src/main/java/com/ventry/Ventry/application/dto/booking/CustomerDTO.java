package com.ventry.Ventry.application.dto.booking;

public record CustomerDTO(
        String customerNumber,
        String firstName,
        String lastName,
        String email,
        String phone,
        String address,
        String city,
        String state,
        String zip,
        String country
) {}
