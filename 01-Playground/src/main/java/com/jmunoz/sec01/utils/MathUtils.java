package com.jmunoz.sec01.utils;

public class MathUtils {

    // Usamos extends para restringir el tipo T a tipos Number.
    // Permite cualquier tipo que extienda de Number.
    public static <T extends Number> double sum(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }
}
