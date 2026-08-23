package com.jmunoz.sec05;

import com.jmunoz.sec05.interfaces.ProductRepository;
import com.jmunoz.sec05.repository.ProductRepositoryServices;
import com.jmunoz.sec05.service.ProductService;
import com.jmunoz.sec05.controller.ProductController;
import com.jmunoz.sec05.view.ProductView;

public class Main {

    static void main() {
        ProductRepository productRepository = new ProductRepositoryServices();
        ProductService productService = new ProductService(productRepository);
        ProductController controller = new ProductController(productService);
        ProductView view = new ProductView(controller);

        view.showMenu();
    }
}
