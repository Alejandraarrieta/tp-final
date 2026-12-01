package ar.edu.diplomatura.fintech.customer.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long id) {
        super("No existe el cliente con ID " + id);
    }
}
