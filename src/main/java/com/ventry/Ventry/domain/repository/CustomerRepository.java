package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.customer.CustomerId;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository {
    Customer saveCustomer(Customer customer);
    Customer findCustomerById(CustomerId customerId);
    Customer findCustomerByEmail(String email);
    List<Customer> findAllCustomers();
}
