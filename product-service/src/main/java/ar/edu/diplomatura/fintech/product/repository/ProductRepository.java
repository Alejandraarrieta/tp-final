package ar.edu.diplomatura.fintech.product.repository;

import java.util.List;

import ar.edu.diplomatura.fintech.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCustomerIdOrderById(Long customerId);
}
