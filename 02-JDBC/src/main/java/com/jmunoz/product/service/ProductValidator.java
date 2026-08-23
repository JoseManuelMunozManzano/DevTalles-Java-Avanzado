package com.jmunoz.product.service;

import com.jmunoz.product.exceptions.InvalidProductException;
import com.jmunoz.product.model.Product;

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
