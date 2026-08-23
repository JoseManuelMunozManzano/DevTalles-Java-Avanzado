package com.jmunoz.sec05.interfaces;

import com.jmunoz.sec05.exceptions.InvalidProductException;
import com.jmunoz.sec05.exceptions.ProductNotFoundException;
import com.jmunoz.sec05.model.Product;

import java.util.List;
import java.util.Optional;

// En una interface todos los métodos son públicos, por lo que no hay que aclararlo.
public interface ProductRepository {

    List<Product> findAll() throws InvalidProductException;
    Optional<Product> findById(Long id);
    void save(Product product);
    void delete(Long id);
    void update(Optional<Product> product) throws ProductNotFoundException;
    boolean existsById(Long id);
}
