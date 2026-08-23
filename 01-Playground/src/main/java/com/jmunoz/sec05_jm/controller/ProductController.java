package com.jmunoz.sec05_jm.controller;

import com.jmunoz.sec05_jm.exception.ProductException;
import com.jmunoz.sec05_jm.exception.ProductValidationException;
import com.jmunoz.sec05_jm.model.Product;
import com.jmunoz.sec05_jm.model.ProductCategory;
import com.jmunoz.sec05_jm.model.ProductRepository;

import java.util.List;
import java.util.Optional;

public class ProductController {

    // Es final para asegurar:
    //   Inmutabilidad, porque la referencia al repositorio no va a cambiar en el controlador.
    //   Seguridad, porque previere errores accidentales como asignar un nuevo repositorio en
    //       otro méto-do del controlador.
    //   Claridad, porque indica a otros desarrolladores del equipo que este repositorio es una
    //       dependencia esencial y constante para el controlador.
    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addProduct(Long id, String name, double price, int stock, ProductCategory category) throws ProductValidationException, ProductException {
        validateProductData(id, name, price, stock, category);
        var product = new Product(id, name, price, stock, category);
        this.productRepository.save(product);
        System.out.println("El producto fue agregado exitosamente");
    }

    public void removeProduct(Long id) throws ProductValidationException, ProductException {
        if (id == null || id <= 0) {
            throw new ProductValidationException("El id no puede ser vacío ni menor o igual que cero");
        }
        this.productRepository.remove(id);
    }

    public void showProducts() throws ProductException, ProductValidationException {
        var products = this.productRepository.findAll();

        if (products.isEmpty()) {
            throw new ProductValidationException("La lista no puede estar vacía");
        }

        products.forEach(System.out::println);
    }

    public void showProductByName(String name) throws ProductException, ProductValidationException {
        var product = this.productRepository.findByName(name);

        if (product.isEmpty()) {
            throw new ProductValidationException("Ese nombre de producto no existe");
        }

        System.out.println(product.get());
    }

    public void showProductsByCategory(ProductCategory category) throws ProductValidationException {
        Optional<List<Product>> products = this.productRepository.findByProductCategory(category);

        if (products.isEmpty()) {
            throw new ProductValidationException("No hay productos que pertenezcan a la categoría %s".formatted(category));
        }

        products.get().forEach(System.out::println);
    }

    public void showHigherPrice() throws ProductValidationException {
        Optional<Product> higherPrice = this.productRepository.findHigherPrice();

        if (higherPrice.isEmpty()) {
            throw new ProductValidationException("La lista no puede estar vacía");
        }

        System.out.printf("El producto %s tiene el precio más alto: $%s%n", higherPrice.get().getName(), higherPrice.get().getPrice());
    }

    public void showHigherPriceThan(double price) throws ProductValidationException {
        Optional<List<Product>> products = this.productRepository.findByHigherPriceThan(price);

        if (products.isEmpty()) {
            throw new ProductValidationException("No hay productos con precio superior a $%s".formatted(price));
        }

        products.get().forEach(System.out::println);
    }

    public void showProductsSortedByPrice() throws ProductValidationException {
        Optional<List<Product>> products = this.productRepository.sortByPrice();

        if (products.isEmpty()) {
            throw new ProductValidationException("La lista no puede estar vacía");
        }

        products.get().forEach(System.out::println);
    }

    public void showProductsSortedByName() throws ProductValidationException {
        Optional<List<Product>> products = this.productRepository.sortByName();

        if (products.isEmpty()) {
            throw new ProductValidationException("La lista no puede estar vacía");
        }

        products.get().forEach(System.out::println);
    }

    public void updateProduct(Long id, String name, double price, int stock, ProductCategory category) throws ProductValidationException, ProductException {
        validateProductData(id, name, price, stock, category);
        var updateProduct = new Product(id, name, price, stock, category);
        this.productRepository.updateProduct(updateProduct);
    }

    private void validateProductData(Long id, String name, double price, int stock, ProductCategory category) throws ProductValidationException {
        if (id == null || id <= 0) {
            throw new ProductValidationException("El id no puede ser vacío ni menor o igual que cero");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new ProductValidationException("El nombre no puede estar vacío");
        }

        if (price <= 0) {
            throw new ProductValidationException("El precio no puede ser menor o igual a 0");
        }

        if (stock <= 0) {
            throw new ProductValidationException("El stock no puede ser menor o igual a 0");
        }

        if (category == null) {
            throw new ProductValidationException("La categoría del producto no existe");
        }
    }
}
