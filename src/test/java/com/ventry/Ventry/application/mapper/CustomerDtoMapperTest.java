package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.application.dto.booking.CustomerDTO;
import com.ventry.Ventry.domain.booking.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

//Test Customer DTO mapping
@SpringBootTest
public class CustomerDtoMapperTest {
    @Autowired
    private CustomerDtoMapper customerDtoMapper;

    private Customer testCustomer;
    private CreateCustomerDTO createCustomerDTO;

    @BeforeEach
    void init() {
        //Given
        testCustomer = new Customer(
                "Adriana",
                "Öl",
                "adriana.oel@students.fhv.at",
                "+43123456789",
                "Hochschulstraße 1",
                "Dornbirn",
                "Vorarlberg",
                "6850",
                "Österreich"
        );
        testCustomer.setCustomerNumber("CUST-2025-002");

        createCustomerDTO = new CreateCustomerDTO(
                "Adriana",
                "Öl",
                "adriana.oel@students.fhv.at",
                "+43123456789",
                "Hochschulstraße 1",
                "Dornbirn",
                "Vorarlberg",
                "6850",
                "Österreich"
        );
    }

    @Test
    void toDto_Success() {
        //Given in @BeforeEach

        //When
        CustomerDTO result = customerDtoMapper.toDto(testCustomer);

        //Then
        assertNotNull(result);
        assertEquals("CUST-2025-002", result.customerNumber());
        assertEquals("Adriana", result.firstName());
        assertEquals("Öl", result.lastName());
        assertEquals("adriana.oel@students.fhv.at", result.email());
        assertEquals("+43123456789", result.phone());
        assertEquals("Hochschulstraße 1", result.address());
        assertEquals("Dornbirn", result.city());
        assertEquals("Vorarlberg", result.state());
        assertEquals("6850", result.zip());
        assertEquals("Österreich", result.country());
    }

    @Test
    void toDomain_Success() {
        //Given in @BeforeEach

        //When
        Customer result = customerDtoMapper.toDomain(createCustomerDTO);

        //Then
        assertNotNull(result);
        assertNull(result.getCustomerNumber()); //@Mapping(target = "customerNumber", ignore = true)
        assertEquals("Adriana", result.getFirstName());
        assertEquals("Öl", result.getLastName());
        assertEquals("adriana.oel@students.fhv.at", result.getEmail());
        assertEquals("+43123456789", result.getPhone());
        assertEquals("Hochschulstraße 1", result.getAddress());
        assertEquals("Dornbirn", result.getCity());
        assertEquals("Vorarlberg", result.getState());
        assertEquals("6850", result.getZip());
        assertEquals("Österreich", result.getCountry());
    }

    @Test
    void toDomain_AllFieldsMapped() {
        //Given in @BeforeEach

        //When
        Customer result = customerDtoMapper.toDomain(createCustomerDTO);

        //Then
        assertNotNull(result.getFirstName());
        assertNotNull(result.getLastName());
        assertNotNull(result.getEmail());
        assertNotNull(result.getPhone());
        assertNotNull(result.getAddress());
        assertNotNull(result.getCity());
        assertNotNull(result.getState());
        assertNotNull(result.getZip());
        assertNotNull(result.getCountry());
    }
}
