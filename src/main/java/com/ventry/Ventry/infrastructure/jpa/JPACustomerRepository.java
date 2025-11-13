package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JPACustomerRepository extends JpaRepository<CustomerEntity, Long> {

    // JPA "Derived Query"
    Optional<CustomerEntity> findByCustomerNumber (String customerNumber);
}
