package com.ventry.Ventry.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long _id;
    private String _firstName;
    private String _lastName;
    private String _email;
    private String _phone;
    private String _address;
    private String _city;
    private String _state;
    private String _zip;
    private String _country;
    private Long _userId;

    public Customer() {

    }

    public Customer(String firstName, String lastName, String email, String phone, String address, String city, String state, String zip, String country, Long userId) {
        _firstName = firstName;
        _lastName = lastName;
        _email = email;
        _phone = phone;
        _address = address;
        _city = city;
        _state = state;
        _zip = zip;
        _country = country;
        _userId = userId;
    }
}
