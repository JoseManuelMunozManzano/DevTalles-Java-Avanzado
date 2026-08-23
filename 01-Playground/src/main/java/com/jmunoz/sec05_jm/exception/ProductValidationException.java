package com.jmunoz.sec05_jm.exception;

// La excepción se cambia a checked porque no la vamo a atrapar con `try .. catch`
// ni en el modelo ni en el controlador, sino que queremos que siga subiendo para
// atraparla en la vista.
public class ProductValidationException extends Exception {
    public ProductValidationException(String message) {
        super(message);
    }
}
