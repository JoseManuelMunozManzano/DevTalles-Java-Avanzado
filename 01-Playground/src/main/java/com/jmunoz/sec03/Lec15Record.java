package com.jmunoz.sec03;

import com.jmunoz.sec03.dto.Product;
import com.jmunoz.sec03.dto.ProductDto;

public class Lec15Record {

    static void main() {
        // Diferencias entre usar una clase y un record.
        Product product = new Product("iphone", 1200.0);
        product.getName();

        ProductDto productDto = new ProductDto("iphone", 1200.0);
        productDto.name();
        productDto.price();
        ProductDto.methodStatic();
    }
}
