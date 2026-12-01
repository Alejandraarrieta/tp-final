package ar.edu.diplomatura.fintech.product.entity;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    private String name;
    @Enumerated(EnumType.STRING)
    private ProductType type;

    protected Product() {
    }

    public Product(Long customerId, String name, ProductType type) {
        this.customerId = customerId;
        this.name = name;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public ProductType getType() {
        return type;
    }
}
