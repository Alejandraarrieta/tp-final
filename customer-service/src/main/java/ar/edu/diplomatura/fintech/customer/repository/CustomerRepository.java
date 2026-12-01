package ar.edu.diplomatura.fintech.customer.repository;

import ar.edu.diplomatura.fintech.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
