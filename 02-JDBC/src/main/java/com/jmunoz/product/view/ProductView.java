package com.jmunoz.product.view;

import com.jmunoz.category.model.Category;
import com.jmunoz.product.controller.ProductController;
import com.jmunoz.product.exceptions.InvalidProductException;
import com.jmunoz.product.exceptions.ProductNotFoundException;
import com.jmunoz.product.model.Product;
import com.jmunoz.product.model.ProductCategory;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ProductView {

    private final ProductController productController;
    private final Scanner scanner;

    public ProductView(ProductController productController) {
        this.productController = productController;
        scanner = new Scanner(System.in);
    }

    public void showMenu() {
        while (true) {
            System.out.println("\nGestión de Productos");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Mostrar Productos");
            System.out.println("3. Buscar Producto por ID");
            System.out.println("4. Eliminar Producto por ID");
            System.out.println("5. Actualizar Producto por ID");
            System.out.println("6. Salir");
            System.out.print("Opción: ");

            // nextInt() solo lee el número, pero no el \n del Intro.
            // Por eso, es necesario ejecutar el nextLine() siguiente, para que consuma el \n pendiente.
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> addProduct();
                case 2 -> showAllProducts();
                case 3 -> findByIdProduct();
                case 4 -> deleteProduct();
                case 5 -> updateProduct();
                case 6 -> {
                    scanner.close();
                    return;
                }
            }
        }
    }

    private void addProduct() {
        try {
            String name = readNonEmptyString("Ingrese el nombre del producto");
            double price = readValidDouble("Ingrese el precio del producto", 1);
            int stock = readValidInteger("Ingrese el stock del producto", 1);
            String categoryName = readNonEmptyString("Ingrese el nombre de la categoría");
            Category category = new Category(categoryName.trim().toUpperCase());
            Product product = new Product(name, price, stock, category);
            productController.addProduct(product);
        } catch (InvalidProductException | ProductNotFoundException | SQLException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("La categoría no existe");
        }
    }

    private void showAllProducts() {
        try {
            List<Product> products = productController.getAllProduct();
            products.forEach(this::showProduct);
        } catch (InvalidProductException e) {
            System.out.println(e.getMessage());
        }
    }

    private void findByIdProduct() {
        try {
            long id = readValidLong("Ingrese el ID del producto", 1);
            Optional<Product> product = productController.getProductById(id);
            if (product.isPresent()) {
                Product product1 = product.get();
                showProduct(product1);
            } else {
                System.out.println("El producto no se encuentra en la BD");
            }
        } catch (InvalidProductException e) {
            System.out.println(e.getMessage());
        }
    }

    private void deleteProduct() {
        try {
            long id = readValidLong("Ingrese el ID del producto", 1);
            productController.removeProduct(id);
        } catch (ProductNotFoundException | InvalidProductException | SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void updateProduct() {
        try {
            long id = readValidLong("Ingrese el ID del producto", 1);
            // Tenemos que traer el producto de la BD, para ver realmente como está en ese momento.
            // Traerlo de la lista puede provocar inconsistencias.
            Optional<Product> productOptional = productController.getProductByIdDB(id);
            if (productOptional.isPresent()) {
                System.out.println("Producto a MODIFICAR");
                Product theProduct = productOptional.get();
                showProduct(theProduct);

                System.out.println("Seleccione el campo que desea modificar");
                System.out.println("1. Nombre");
                System.out.println("2. Precio");
                System.out.println("3. Stock");
                System.out.println("4. Categoría");
                System.out.println("5. TODOS");
                System.out.println("6. Salir");
                System.out.print("Opción: ");

                int option = scanner.nextInt();
                scanner.nextLine();
                switch (option) {
                    case 1 -> productOptional.get().setName(readNonEmptyString("Ingrese el nuevo nombre"));
                    case 2 -> productOptional.get().setPrice(readValidDouble("Ingrese el nuevo precio", 1));
                    case 3 -> productOptional.get().setStock(readValidInteger("Ingrese el stock del producto", 0));
                    case 4 -> {
                        String categoryName = readNonEmptyString("Ingrese el nombre de la categoría");
                        Category category = new Category(categoryName.trim().toUpperCase());
                        productOptional.get().setCategory(category);
                    }
                    case 5 -> {
                        productOptional.get().setName(readNonEmptyString("Ingrese el nombre del producto"));
                        productOptional.get().setPrice(readValidDouble("Ingrese el precio del producto", 1));
                        productOptional.get().setStock(readValidInteger("Ingrese el stock del producto", 1));
                        String categoryName = readNonEmptyString("Ingrese el nombre de la categoría");
                        Category category = new Category(categoryName.trim().toUpperCase());
                        productOptional.get().setCategory(category);
                    }
                    case 6 -> {
                        return;
                    }
                }

                productController.updateProduct(theProduct);
            } else {
                System.out.println("El producto no existe...");
            }
        } catch (ProductNotFoundException | InvalidProductException | SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showProduct(Product product) {
        System.out.println("\n Producto");
        System.out.println("Id: " + product.getId());
        System.out.println("Nombre: " + product.getName());
        System.out.println("Precio: " + product.getPrice());
        System.out.println("Stock: " + product.getStock());
        System.out.println("Categoría: " + product.getCategory());
        System.out.println("--------------------------");
    }

    private String readNonEmptyString(String message) {
        String input;
        do {
            System.out.println(message);
            input = scanner.nextLine().trim();
            if (input.length() < 3) {
                System.out.println("El valor no puede ser vacío o el nombre es muy corto");
            }
        } while (input.length() < 3);

        return input;
    }

    private long readValidLong(String message, long min) {
        long value;
        do {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            try {
                value = Long.parseLong(input);

                if (value < min) {
                    System.out.println("El valor informado debe ser al menos " + min);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
            }
        } while (true);
    }

    private int readValidInteger(String message, long min) {
        int value;
        do {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            try {
                value = Integer.parseInt(input);

                if (value < min) {
                    System.out.println("El valor informado debe ser al menos " + min);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
            }
        } while (true);
    }

    private double readValidDouble(String message, long min) {
        double value;
        do {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            try {
                value = Double.parseDouble(input);

                if (value < min) {
                    System.out.println("El valor informado debe ser al menos " + min);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
            }
        } while (true);
    }

}
