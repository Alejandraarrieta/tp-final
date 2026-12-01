package ar.edu.diplomatura.fintech.customer.exception;

public class ProductServiceUnavailableException extends RuntimeException {

    public ProductServiceUnavailableException(Long customerId, Throwable cause) {
        super("No se pudieron consultar los productos del cliente " + customerId, cause);
    }
}
