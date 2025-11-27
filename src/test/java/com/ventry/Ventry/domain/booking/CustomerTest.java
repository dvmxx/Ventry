package com.ventry.Ventry.domain.booking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Test Customer domain model
public class CustomerTest {

    private Customer customer;

    @BeforeEach
    void init() {
        //Given
        customer = new Customer(
                "Isaac",
                "Hunt",
                "isaac.hunt@gmail.com",
                "+44123123123",
                "Englishstreet 4",
                "London",
                "London",
                "4564",
                "England"
        );
    }

    @Test
    void createCustomer_WithConstructor() {
        //Given (in @BeforeEach)

        //Then
        assertNotNull(customer);
        assertEquals("Isaac", customer.getFirstName());
        assertEquals("Hunt", customer.getLastName());
        assertEquals("isaac.hunt@gmail.com", customer.getEmail());
        assertEquals("+44123123123", customer.getPhone());
        assertEquals("Englishstreet 4", customer.getAddress());
        assertEquals("London", customer.getCity());
        assertEquals("London", customer.getState());
        assertEquals("4564", customer.getZip());
        assertEquals("England", customer.getCountry());
    }

    @Test
    void setCustomerNumber_Success() {
        //Given in @BeforeEach

        //When
        customer.setCustomerNumber("CUST-2025-003");

        //Then
        assertEquals("CUST-2025-003", customer.getCustomerNumber());
    }

    @Test
    void setFirstName_Success() {
        //Given in @BeforeEach

        //When
        customer.setFirstName("Isaac");

        //Then
        assertEquals("Isaac", customer.getFirstName());
    }

    @Test
    void setLastName_Success() {
        //Given in @BeforeEach

        //When
        customer.setLastName("Hunt");

        //Then
        assertEquals("Hunt", customer.getLastName());
    }

    @Test
    void setEmail_Success() {
        //Given in @BeforeEach

        //When
        customer.setEmail("isaac.hunt@gmail.com");

        //Then
        assertEquals("isaac.hunt@gmail.com", customer.getEmail());
    }

    @Test
    void setPhone_Success() {
        //Given in @BeforeEach

        //When
        customer.setPhone("+44123123123");

        //Then
        assertEquals("+44123123123", customer.getPhone());
    }

    @Test
    void setAddress_Success() {
        //Given in @BeforeEach

        //When
        customer.setAddress("England");

        //Then
        assertEquals("England", customer.getAddress());
    }

    @Test
    void setCity_Success() {
        //Given in @BeforeEach

        //When
        customer.setCity("London");

        //Then
        assertEquals("London", customer.getCity());
    }

    @Test
    void setState_Success() {
        //Given in @BeforeEach

        //When
        customer.setState("England");

        //Then
        assertEquals("England", customer.getState());
    }

    @Test
    void setZip_Success() {
        //Given in @BeforeEach

        //When
        customer.setZip("4564");

        //Then
        assertEquals("4564", customer.getZip());
    }

    @Test
    void setCountry_Success() {
        //Given in @BeforeEach

        //When
        customer.setCountry("England");

        //Then
        assertEquals("England", customer.getCountry());
    }

    @Test
    void createCustomer_WithDefaultConstructor() {
        //Given & When
        Customer emptyCustomer = new Customer();

        //Then
        assertNotNull(emptyCustomer);
        assertNull(emptyCustomer.getCustomerNumber());
        assertNull(emptyCustomer.getFirstName());
    }

    @Test
    void allGettersReturnCorrectValues() {
        //Given (in @BeforeEach)

        //When & Then
        assertNotNull(customer.getFirstName());
        assertNotNull(customer.getLastName());
        assertNotNull(customer.getEmail());
        assertNotNull(customer.getPhone());
        assertNotNull(customer.getAddress());
        assertNotNull(customer.getCity());
        assertNotNull(customer.getState());
        assertNotNull(customer.getZip());
        assertNotNull(customer.getCountry());
    }
}
