package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.repository.CustomerRepository;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import com.ventry.Ventry.infrastructure.jpa.JPACustomerRepository;
import com.ventry.Ventry.infrastructure.mapper.CustomerEntityMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CustomerRepositoryImplementation implements CustomerRepository {

    private static final Logger logger = LoggerFactory.getLogger(CustomerRepositoryImplementation.class);

    @Autowired
    JPACustomerRepository jpaCustomerRepository;

    @Autowired
    CustomerEntityMapper customerEntityMapper;

    @Override
    public Customer saveCustomer(Customer customer) {
        logger.info("CustomerRepository.saveCustomer called");
        logger.info("About to call customerEntityMapper.toEntity...");
        CustomerEntity customerEntity = customerEntityMapper.toEntity(customer);
        logger.info("Entity created, about to call jpaCustomerRepository.save...");
        CustomerEntity savedEntity = jpaCustomerRepository.save(customerEntity);
        logger.info("Entity saved, about to call mapper.toDomain...");
        Customer result = customerEntityMapper.toDomain(savedEntity);
        logger.info("Returning customer with ID: {}", result.getId() != null ? result.getId().value() : "null");
        return result;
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
