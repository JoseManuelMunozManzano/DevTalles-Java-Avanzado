package com.jmunoz.sec05_jm.model;

import com.jmunoz.sec05_jm.exception.ProductException;
import com.jmunoz.sec05_jm.persistence.ProductPersistence;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    List<Product> products;

    public ProductRepository() {
        products = ProductPersistence.loadProducts();
    }

    public void save(Product product) throws ProductException {
        if (product == null) {
            throw new ProductException("El producto no puede ser nulo");
        }

        // Sobreescribimos en la clase Product los métodos equals() y hashCode() para poder
        // usar contains de forma correcta.
        if (products.contains(product)) {
            throw new ProductException("El producto ya existe en nuestra BD");
        }

        products.add(product);
        ProductPersistence.saveProducts(products);
    }

    public Optional<Product> findById(Long id) {
        return products.stream().filter(product -> product.getId().equals(id)).findFirst();
    }

    public void remove(Long id) throws ProductException {
        var product = findById(id);

        if (product.isEmpty()) {
            throw new ProductException("El producto no puede ser nulo");
        }

        products.remove(product.get());
        ProductPersistence.saveProducts(products);
    }

    public List<Product> findAll() throws ProductException {
        if (products.isEmpty()) {
            throw new ProductException("La lista está vacía");
        }

        return products;
    }

    public Integer findIndexById(Long id) {
        return products.indexOf(findById(id).orElse(null));
    }

    public Optional<Product> findByName(String name) {
        return products.stream().filter(product -> product.getName().equalsIgnoreCase(name)).findFirst();
    }

    public Optional<List<Product>> findByProductCategory(ProductCategory category) {
        return Optional.of(products.stream().filter(product -> product.getCategory().equals(category)).toList());
    }

    public Optional<Product> findHigherPrice() {
        return products.stream().max(Comparator.comparingDouble(Product::getPrice));
    }

    public Optional<List<Product>> findByHigherPriceThan(double price) {
        return Optional.of(products.stream().filter(p -> p.getPrice() > price).toList());
    }

    public Optional<List<Product>> sortByPrice() {
        return Optional.of(products.stream().sorted(Comparator.comparingDouble(Product::getPrice)).toList());
    }

    public Optional<List<Product>> sortByName() {
        return Optional.of(products.stream().sorted(Comparator.comparing(Product::getName)).toList());
    }

    public void updateProduct(Product updatedProduct) throws ProductException {
        if (updatedProduct == null) {
            throw new ProductException("El producto no puede ser nulo");
        }

        var index = findIndexById(updatedProduct.getId());
        if (index == -1) {
            throw new ProductException("El índice no es válido");
        }

        products.set(index, updatedProduct);
        ProductPersistence.saveProducts(products);
    }
}
