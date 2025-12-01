package com.ventry.Ventry.domain.customer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerIdTest {

    @Test
    void createCustomerId_WithValidValue() {
        //Given & When
        CustomerId customerId = new CustomerId(1L);

        //Then
        assertNotNull(customerId);
        assertEquals(1L, customerId.value());
    }

    @Test
    void createCustomerId_WithNullValue_ThrowsException() {
        //Given & When & Then
        assertThrows(IllegalArgumentException.class, () -> new CustomerId(null));
    }

    @Test
    void createCustomerId_WithZeroValue_ThrowsException() {
        //Given & When & Then
        assertThrows(IllegalArgumentException.class, () -> new CustomerId(0L));
    }

    @Test
    void createCustomerId_WithNegativeValue_ThrowsException() {
        //Given & When & Then
        assertThrows(IllegalArgumentException.class, () -> new CustomerId(-1L));
    }

    @Test
    void customerIdEquals_WithSameValue() {
        //Given
        CustomerId id1 = new CustomerId(1L);
        CustomerId id2 = new CustomerId(1L);

        //When & Then
        assertEquals(id1, id2);
    }

    @Test
    void customerIdEquals_WithDifferentValue() {
        //Given
        CustomerId id1 = new CustomerId(1L);
        CustomerId id2 = new CustomerId(2L);

        //When & Then
        assertNotEquals(id1, id2);
    }
}
