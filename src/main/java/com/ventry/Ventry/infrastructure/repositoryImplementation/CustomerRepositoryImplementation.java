package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.repository.CustomerRepository;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import com.ventry.Ventry.infrastructure.jpa.JPACustomerRepository;
import com.ventry.Ventry.infrastructure.mapper.CustomerEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CustomerRepositoryImplementation implements CustomerRepository {

    @Autowired
    JPACustomerRepository jpaCustomerRepository;

    @Autowired
    CustomerEntityMapper customerEntityMapper;

    @Override
    public Customer saveCustomer(Customer customer) {
        CustomerEntity customerEntity = customerEntityMapper.toEntity(customer);
        CustomerEntity savedEntity = jpaCustomerRepository.save(customerEntity);
        return customerEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Customer findCustomerById(com.ventry.Ventry.domain.customer.CustomerId customerId) {
        Optional<CustomerEntity> entityOptional = jpaCustomerRepository.findById(customerId.value());

        if (entityOptional.isPresent()) {
            return customerEntityMapper.toDomain(entityOptional.get());
        }

        return new Customer();
    }

    @Override
    public Customer findCustomerByEmail(String email) {
        // This requires adding a custom query method to JPACustomerRepository
        // For now, return empty customer
        return new Customer();
    }

    @Override
    public List<Customer> findAllCustomers() {
        List<CustomerEntity> entityList = jpaCustomerRepository.findAll();
        return entityList.stream()
                .map(entity -> customerEntityMapper.toDomain(entity))
                .collect(Collectors.toList());
    }
}
