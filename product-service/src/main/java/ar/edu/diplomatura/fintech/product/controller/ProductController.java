package ar.edu.diplomatura.fintech.product.controller;

import java.util.List;

import ar.edu.diplomatura.fintech.product.dto.ProductRequest;
import ar.edu.diplomatura.fintech.product.dto.ProductResponse;
import ar.edu.diplomatura.fintech.product.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest request) {
        return service.create(request);
    }

    @GetMapping("/customer/{customerId}")
    public List<ProductResponse> findByCustomer(@PathVariable @Positive Long customerId) {
        return service.findByCustomer(customerId);
    }
}
