package com.jmunoz.sec05_jm.view;

import com.jmunoz.sec05_jm.controller.ProductController;
import com.jmunoz.sec05_jm.exception.ProductException;
import com.jmunoz.sec05_jm.exception.ProductValidationException;
import com.jmunoz.sec05_jm.model.Product;
import com.jmunoz.sec05_jm.model.ProductCategory;

import java.util.Arrays;
import java.util.Scanner;

public class ProductView {

    private final ProductController productController;
    private final Scanner scanner;

    public ProductView(ProductController productController) {
        this.productController = productController;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        while (true) {
            System.out.println("\nGestión de Productos");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Eliminar Producto");
            System.out.println("3. Actualizar Producto");
            System.out.println("4. Mostrar Productos");
            System.out.println("5. Mostrar Productos de una Categoría");
            System.out.println("6. Mostrar Producto dado un Nombre");
            System.out.println("7. Mostrar Productos a partir de un Precio");
            System.out.println("8. Mostrar Productos Ordenados por Nombre");
            System.out.println("9. Mostrar Productos Ordenados por Precio");
            System.out.println("10. Mostrar Producto con mayor Precio");
            System.out.println("11. Salir");
            System.out.println("Seleccione una opción");

            String option = scanner.nextLine();
            switch (option) {
                case "1" -> addProductView();
                case "2" -> removeProductView();
                case "3" -> updateProductView();
                case "4" -> showProductsView();
                case "5" -> showProductsByCategoryView();
                case "6" -> showProductByNameView();
                case "7" -> showProductsWithHigherPriceThanView();
                case "8" -> showProductsSortedByNameView();
                case "9" -> showProductsSortedByPriceView();
                case "10" -> showProducWithHigherPriceView();
                case "11" -> {
                    System.out.println("Saliendo del sistema");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Opción inválida. Intente nuevamente");
            }
        }
    }

    private void addProductView() {
        try {
            var product = getProductInput();
            productController.addProduct(product.getId(), product.getName(), product.getPrice(), product.getStock(), product.getCategory());
        } catch (ProductValidationException | ProductException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void removeProductView() {
        try {
            long id = getProductId();
            this.productController.removeProduct(id);
        } catch (ProductValidationException | ProductException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void updateProductView() {
        try {
            var product = getProductInput();
            productController.updateProduct(product.getId(), product.getName(), product.getPrice(), product.getStock(), product.getCategory());
            System.out.println("Producto actualizado correctamente");
        } catch (ProductValidationException | ProductException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showProductsView() {
        try {
            System.out.println("Lista de Productos");
            this.productController.showProducts();
        } catch (ProductException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showProductsByCategoryView() {
        try {
            ProductCategory category = getProductCategory();
            this.productController.showProductsByCategory(category);
        } catch (ProductValidationException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showProductByNameView() {
        try {
            String name = getProductName();
            this.productController.showProductByName(name);
        } catch (ProductValidationException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showProductsSortedByNameView() {
        try {
            this.productController.showProductsSortedByName();
        } catch (ProductValidationException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showProductsSortedByPriceView() {
        try {
            this.productController.showProductsSortedByPrice();
        } catch (ProductValidationException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showProducWithHigherPriceView() {
        try {
            this.productController.showHigherPrice();
        } catch (ProductValidationException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showProductsWithHigherPriceThanView() {
        try {
            double price = getProductPrice();
            this.productController.showHigherPriceThan(price);
        } catch (ProductValidationException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    private Product getProductInput() {
        Long id = getProductId();
        String name = getProductName();
        double price = getProductPrice();
        int stock = getProductStock();
        ProductCategory category = getProductCategory();

        return new Product(id, name, price, stock, category);
    }

    private Long getProductId() {
        long id = 0L;
        do {
            System.out.println("Ingresar ID");
            try {
                id = scanner.nextLong();
                scanner.nextLine();
                if (id <= 0) {
                    System.out.println("El id no puede ser menor o igual que 0");
                }
            } catch (Exception e) {
                System.out.println("El id tiene que ser un número mayor que 0");
                scanner.nextLine();
            }
        } while (id <= 0);

        return id;
    }

    private String getProductName() {
        String name;
        do {
            System.out.println("Ingrese el Nombre");
            name = scanner.nextLine();
            if (name.isEmpty()) {
                System.out.println("El nombre no puede estar vacío");
            }
        } while (name.isEmpty());

        return name;
    }

    private double getProductPrice() {
        double price = 0;
        do {
            System.out.println("Ingresar Precio");
            try {
                price = scanner.nextDouble();
                scanner.nextLine();
                if (price <= 0) {
                    System.out.println("El precio no puede ser menor o igual que 0");
                }
            } catch (Exception e) {
                System.out.println("El precio tiene que ser un número mayor que 0");
                scanner.nextLine();
            }
        } while (price <= 0);

        return price;
    }

    private int getProductStock() {
        int stock = 0;
        do {
            System.out.println("Ingresar Stock");
            try {
                stock = scanner.nextInt();
                scanner.nextLine();
                if (stock <= 0) {
                    System.out.println("El stock no puede ser menor o igual que 0");
                }
            } catch (Exception e) {
                System.out.println("El stock tiene que ser un número mayor que 0");
                scanner.nextLine();
            }
        } while (stock <= 0);

        return stock;
    }

    private ProductCategory getProductCategory() {
        ProductCategory productCategory = null;
        var productsCategories = ProductCategory.values();
        boolean exit = false;

        do {
            System.out.println("Ingresar Código de Categoría de Producto siguiente: ");
            Arrays.stream(productsCategories).forEach(c -> System.out.printf("%d: %s%n", c.ordinal(), c.name()));
            try {
                int categoryCode = scanner.nextInt();
                scanner.nextLine();
                if (Arrays.stream(productsCategories).noneMatch(p -> p.ordinal() == categoryCode )) {
                    System.out.println("Ese código de categoría no existe");
                } else {
                    exit = true;
                    productCategory = Arrays.stream(productsCategories).filter(p -> p.ordinal() == categoryCode).findFirst().get();
                }
            } catch (Exception e) {
                System.out.println("El código de categoría tiene que ser un número de los indicados");
                scanner.nextLine();
            }
        } while (!exit);

        return productCategory;
    }

}
