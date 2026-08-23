package com.jmunoz.product.repository;

import com.jmunoz.category.persistence.CategoryDAO;
import com.jmunoz.db.ConnectionPool;
import com.jmunoz.product.exceptions.InvalidProductException;
import com.jmunoz.product.exceptions.ProductNotFoundException;
import com.jmunoz.product.interfaces.ProductRepository;
import com.jmunoz.product.model.Product;
import com.jmunoz.product.persistence.ProductDAO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Lo que son búsquedas, ya no tiene sentido ir a BD, porque lo tenemos en la lista
// que vamos actualizando en paralelo. Optimizamos nuestros recursos.
// Ojo, es como to-do, si tenemos millones de productos, tener una lista en memoria
// puede ser un problema.
public class ProductRepositoryServices implements ProductRepository {

    private final List<Product> products;
    private final ProductDAO productDAO;
    private final CategoryDAO categoryDAO;

    // En mi repositorio híbrido, nada más crear la clase, obtengo en la lista
    // todos los productos.
    // Recordar que lanzamos las excepciones hacia arriba.
    public ProductRepositoryServices(CategoryDAO categoryDAO) throws SQLException, InvalidProductException {
        this.productDAO = new ProductDAO(categoryDAO);
        this.categoryDAO = categoryDAO;
        try (Connection connection = ConnectionPool.getConnection()) {
            this.products = productDAO.findAll(connection);
        } catch (SQLException e) {
            throw new InvalidProductException("Error al inicializar la lista " + e.getMessage());
        }
    }

    public List<Product> getProducts() {
        return products;
    }

    public ProductDAO getProductDAO() {
        return productDAO;
    }

    public CategoryDAO getCategoryDAO() {
        return categoryDAO;
    }

    @Override
    public List<Product> findAll() throws InvalidProductException {
        if (products.isEmpty()) {
            throw new InvalidProductException("La lista está vacía");
        }

        return new ArrayList<>(products);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    // Búsqueda directa en BD
    @Override
    public Optional<Product> findByIdDB(Connection connection, Long id) throws SQLException {
        return productDAO.findById(connection, id);
    }

    // Guardamos en la lista y en BD
    @Override
    public Product save(Connection connection, Product product) throws SQLException {
        Product newProduct = productDAO.save(connection, product);
        products.add(newProduct);
        return newProduct;
    }

    // Eliminamos en la lista y en BD
    @Override
    public void delete(Connection connection, Long id) throws SQLException {
        // Lo hacemos así porque QUEREMOS modificar la lista original.
        // Pero esto rompe con el principio de función pura (inmutabilidad) de la
        // programación funcional.
        products.removeIf(product -> product.getId().equals(id));
        productDAO.delete(connection, id);
    }

    // Actualizamos en la lista y en BD
    @Override
    public void update(Connection connection, Optional<Product> existingProductOptional) throws ProductNotFoundException, SQLException {
        if (existingProductOptional.isPresent()) {
            Long idToUpdate = existingProductOptional.get().getId();
            int index = findIndexById(idToUpdate);
            if (index != -1) {
                products.set(index, existingProductOptional.get());
                productDAO.update(connection, existingProductOptional.get());
            } else {
                throw new ProductNotFoundException("El producto que quiere actualizar no existe");
            }
        } else {
            throw new ProductNotFoundException("El producto que quiere actualizar no existe");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return products.stream().anyMatch(product -> product.getId().equals(id));
    }

    private int findIndexById(Long id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
