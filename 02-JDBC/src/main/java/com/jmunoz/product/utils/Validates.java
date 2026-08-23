package com.jmunoz.product.utils;

import com.jmunoz.product.exceptions.InvalidProductException;

// Métodos utiles con el sentido de practicar genéricos.
public class Validates {

    public static <T extends Number> void validateNumber(T value, String message) throws InvalidProductException {
        if (value == null) {
            throw new InvalidProductException(message);
        }
    }

    public static <T> void validateObject(T obj, String message) throws InvalidProductException {
        if (obj == null) {
            throw new InvalidProductException(message);
        }
    }

    public static void validateText(String txt, String message) throws InvalidProductException {
        if (txt == null || txt.isEmpty()) {
            throw new InvalidProductException(message);
        }
    }
}
