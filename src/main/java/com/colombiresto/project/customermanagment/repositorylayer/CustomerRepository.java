package com.colombiresto.project.customermanagment.repositorylayer;

import com.colombiresto.project.customermanagment.domainlayer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    Optional<Customer> findByCustomerIdValue(UUID value);
    boolean existsByCustomerIdValue(UUID value);
    boolean existsByContactInfoEmail(String email);
}
