package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPACustomerRepository extends JpaRepository<Customer, Long> {
}
