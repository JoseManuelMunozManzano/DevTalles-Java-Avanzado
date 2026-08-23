package com.jmunoz.sec05_jm;

import com.jmunoz.sec05_jm.controller.ProductController;
import com.jmunoz.sec05_jm.model.ProductRepository;
import com.jmunoz.sec05_jm.view.ProductView;

public class Main {

    static void main() {
        ProductRepository repository = new ProductRepository();
        ProductController controller = new ProductController(repository);
        ProductView view = new ProductView(controller);

        view.showMenu();
    }
}
