package ar.edu.diplomatura.fintech.customer.controller;

import java.util.List;

import ar.edu.diplomatura.fintech.customer.dto.CustomerRequest;
import ar.edu.diplomatura.fintech.customer.dto.CustomerResponse;
import ar.edu.diplomatura.fintech.customer.service.CustomerService;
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
import ar.edu.diplomatura.fintech.customer.dto.ProductResponse;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(@Valid @RequestBody CustomerRequest request) {
        return service.create(request);
    }

    @GetMapping("/{id}")
    public CustomerResponse findById(@PathVariable @Positive Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public CustomerResponse update(@PathVariable @Positive Long id, @Valid @RequestBody CustomerRequest request) {
        return service.update(id, request);
    }

    @GetMapping("/{id}/products")
    public List<ProductResponse> findProducts(@PathVariable @Positive Long id) {
        return service.findProducts(id);
    }
}
