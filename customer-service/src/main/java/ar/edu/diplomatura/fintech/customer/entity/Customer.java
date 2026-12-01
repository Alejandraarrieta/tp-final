package ar.edu.diplomatura.fintech.customer.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String document;
    private String email;
    @Column(precision = 19, scale = 2)
    private BigDecimal balance;

    protected Customer() {
    }

    public Customer(String name, String document, String email, BigDecimal balance) {
        update(name, document, email, balance);
    }

    public void update(String name, String document, String email, BigDecimal balance) {
        this.name = name;
        this.document = document;
        this.email = email;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDocument() {
        return document;
    }

    public String getEmail() {
        return email;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
