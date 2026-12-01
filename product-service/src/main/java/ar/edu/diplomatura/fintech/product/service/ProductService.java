package ar.edu.diplomatura.fintech.product.service;

import java.util.List;

import ar.edu.diplomatura.fintech.product.dto.ProductRequest;
import ar.edu.diplomatura.fintech.product.dto.ProductResponse;
import ar.edu.diplomatura.fintech.product.mapper.ProductMapper;
import ar.edu.diplomatura.fintech.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponse create(ProductRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    public List<ProductResponse> findByCustomer(Long customerId) {
        return repository.findByCustomerIdOrderById(customerId).stream()
                .map(mapper::toResponse)
                .toList();
    }
}
