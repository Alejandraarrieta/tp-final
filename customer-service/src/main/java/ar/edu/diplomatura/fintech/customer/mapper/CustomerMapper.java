package ar.edu.diplomatura.fintech.customer.mapper;

import ar.edu.diplomatura.fintech.customer.dto.CustomerRequest;
import ar.edu.diplomatura.fintech.customer.dto.CustomerResponse;
import ar.edu.diplomatura.fintech.customer.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequest request) {
        return new Customer(request.name(), request.document(), request.email(), request.balance());
    }

    public void updateEntity(Customer entity, CustomerRequest request) {
        entity.update(request.name(), request.document(), request.email(), request.balance());
    }

    public CustomerResponse toResponse(Customer entity) {
        return new CustomerResponse(entity.getId(), entity.getName(), entity.getDocument(), entity.getEmail(), entity.getBalance());
    }
}
