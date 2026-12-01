package ar.edu.diplomatura.fintech.customer.client;

import java.util.List;

import ar.edu.diplomatura.fintech.customer.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/products/customer/{customerId}")
    List<ProductResponse> findByCustomer(@PathVariable("customerId") Long customerId);
}
