package ar.edu.diplomatura.fintech.customer.service;

import java.util.List;

import ar.edu.diplomatura.fintech.customer.client.ProductClient;
import ar.edu.diplomatura.fintech.customer.dto.CustomerRequest;
import ar.edu.diplomatura.fintech.customer.dto.CustomerResponse;
import ar.edu.diplomatura.fintech.customer.dto.ProductResponse;
import ar.edu.diplomatura.fintech.customer.entity.Customer;
import ar.edu.diplomatura.fintech.customer.exception.CustomerNotFoundException;
import ar.edu.diplomatura.fintech.customer.exception.ProductServiceResponseException;
import ar.edu.diplomatura.fintech.customer.exception.ProductServiceUnavailableException;
import ar.edu.diplomatura.fintech.customer.mapper.CustomerMapper;
import ar.edu.diplomatura.fintech.customer.repository.CustomerRepository;
import feign.FeignException;
import feign.RetryableException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;
    private final ProductClient productClient;

    public CustomerService(CustomerRepository repository, CustomerMapper mapper, ProductClient productClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.productClient = productClient;
    }

    public CustomerResponse create(CustomerRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    public CustomerResponse findById(Long id) {
        return mapper.toResponse(requireCustomer(id));
    }

    @Transactional
    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = requireCustomer(id);
        mapper.updateEntity(customer, request);
        return mapper.toResponse(customer);
    }

    public List<ProductResponse> findProducts(Long id) {
        requireCustomer(id);
        try {
            return productClient.findByCustomer(id);
        } catch (FeignException exception) {
            if (exception.status() == 503 || (exception instanceof RetryableException && exception.status() == -1)) {
                throw new ProductServiceUnavailableException(id, exception);
            }
            throw new ProductServiceResponseException(id, exception);
        }
    }

    private Customer requireCustomer(Long id) {
        return repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }
}
