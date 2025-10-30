package com.ventry.Ventry.presistence;

import com.ventry.Ventry.domain.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
