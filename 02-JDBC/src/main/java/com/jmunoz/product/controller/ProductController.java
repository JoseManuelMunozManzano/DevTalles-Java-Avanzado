package com.jmunoz.product.controller;

import com.jmunoz.product.exceptions.InvalidProductException;
import com.jmunoz.product.exceptions.ProductNotFoundException;
import com.jmunoz.product.model.Product;
import com.jmunoz.product.service.ProductService;
import com.jmunoz.product.utils.Validates;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// En el controlador se hace un primer filtro de validaciones, antes de llegar al servicio.
// Son validaciones de datos esperados (no vacíos ni nulos), no de lógica de negocio, que se hacen en el servicio.
// Las validaciones de como se almacenan los datos se hacen en el repository.
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    public void addProduct(Product product) throws InvalidProductException, SQLException, ProductNotFoundException {
        Validates.validateObject(product, "El producto no puede ser nulo");
        productService.saveProduct(product);
    }

    public void removeProduct(Long id) throws ProductNotFoundException, InvalidProductException, SQLException {
        Validates.validateNumber(id, "El ID no puede ser nulo");
        productService.deleteProduct(id);
    }

    public List<Product> getAllProduct() throws InvalidProductException {
        return productService.getAllProducts();
    }

    public Optional<Product> getProductById(Long id) throws InvalidProductException {
        Validates.validateNumber(id, "El ID no puede ser nulo");
        return productService.getProductById(id);
    }

    public Optional<Product> getProductByIdDB(Long id) throws InvalidProductException, SQLException {
        Validates.validateNumber(id, "El ID no puede ser nulo");
        return productService.getProductByIdDB(id);
    }

    public void updateProduct(Product product) throws ProductNotFoundException, InvalidProductException, SQLException {
        Validates.validateObject(product, "El producto no puede ser nulo");
        productService.updateProduct(product);
    }
}
