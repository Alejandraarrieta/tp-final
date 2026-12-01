package ar.edu.diplomatura.fintech.customer.exception;

public class ProductServiceResponseException extends RuntimeException {

    public ProductServiceResponseException(Long customerId, Throwable cause) {
        super("Respuesta inesperada al consultar los productos del cliente " + customerId, cause);
    }
}
