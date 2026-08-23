package com.jmunoz.sec05.service;

import com.jmunoz.sec05.exceptions.InvalidProductException;
import com.jmunoz.sec05.model.Product;

// Aquí es donde tendremos las validaciones de lógica de negocio.
public class ProductValidator {

    public static void validate(Product product) throws InvalidProductException {

        if (product.getPrice() <= 0) {
            throw new InvalidProductException("El precio debe ser mayor a cero");
        }

        if (product.getStock() < 0) {
            throw new InvalidProductException("El stock no puede ser negativo");
        }
    }
}
