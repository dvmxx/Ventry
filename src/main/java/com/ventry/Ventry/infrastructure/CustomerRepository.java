package com.ventry.Ventry.infrastructure;

import com.ventry.Ventry.infrastructure.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
