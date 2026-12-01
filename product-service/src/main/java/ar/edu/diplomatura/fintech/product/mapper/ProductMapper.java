package ar.edu.diplomatura.fintech.product.mapper;

import ar.edu.diplomatura.fintech.product.dto.ProductRequest;
import ar.edu.diplomatura.fintech.product.dto.ProductResponse;
import ar.edu.diplomatura.fintech.product.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {
        return new Product(request.customerId(), request.name(), request.type());
    }

    public ProductResponse toResponse(Product entity) {
        return new ProductResponse(entity.getId(), entity.getCustomerId(), entity.getName(), entity.getType());
    }
}
