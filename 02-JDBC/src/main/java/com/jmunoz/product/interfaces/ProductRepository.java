package com.jmunoz.product.interfaces;

import com.jmunoz.product.exceptions.InvalidProductException;
import com.jmunoz.product.exceptions.ProductNotFoundException;
import com.jmunoz.product.model.Product;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

// En una interface todos los métodos son públicos, por lo que no hay que aclararlo.
public interface ProductRepository {

    List<Product> findAll() throws InvalidProductException;
    Optional<Product> findById(Long id);
    Optional<Product> findByIdDB(Connection connection, Long id) throws SQLException;
    Product save(Connection connection, Product product) throws SQLException;
    void delete(Connection connection, Long id) throws SQLException;
    void update(Connection connection, Optional<Product> product) throws ProductNotFoundException, SQLException;
    boolean existsById(Long id);
}
