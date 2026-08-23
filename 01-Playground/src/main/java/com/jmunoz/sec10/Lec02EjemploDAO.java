package com.jmunoz.sec10;

import com.jmunoz.sec10.product.Product;
import com.jmunoz.sec10.product.ProductDAO;

import java.util.List;

public class Lec02EjemploDAO {
    static void main() {
        ProductDAO dao = new ProductDAO();

        Product product = new Product("Monitor Samsung 2026", 200.00, 10);

        dao.save(product);

        List<Product>  productList = dao.findAll();
        productList.forEach(System.out::println);
    }
}
