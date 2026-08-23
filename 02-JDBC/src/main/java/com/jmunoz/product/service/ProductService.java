package com.jmunoz.product.service;

import com.jmunoz.category.model.Category;
import com.jmunoz.db.ConnectionPool;
import com.jmunoz.product.exceptions.InvalidProductException;
import com.jmunoz.product.exceptions.ProductNotFoundException;
import com.jmunoz.product.interfaces.ProductRepository;
import com.jmunoz.product.model.Product;
import com.jmunoz.product.repository.ProductRepositoryServices;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() throws InvalidProductException {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Optional<Product> getProductByIdDB(Long id) throws SQLException {
        try (Connection connection = ConnectionPool.getConnection()) {
            return productRepository.findByIdDB(connection, id);
        }
    }

    public void saveProduct(Product product) throws InvalidProductException, SQLException, ProductNotFoundException {
        Connection connection = null;

        try {
            connection = ConnectionPool.getConnection();
            connection.setAutoCommit(false);

            ProductValidator.validate(product);

            if (!productRepository.existsById(product.getId())) {
                // Tenemos que castear esto así porque productRepository es del tipo de la interface,
                // que no contiene el méto-do getCategoryDAO()
                Optional<Category> optionalCategory = ((ProductRepositoryServices) productRepository)
                        .getCategoryDAO().findCategoryByName(connection, product.getCategory().getName());

                if (optionalCategory.isPresent()) {
                    product.setCategory(optionalCategory.get());
                } else {
                    Optional<Category> optionalNewCategory = ((ProductRepositoryServices) productRepository)
                            .getCategoryDAO().save(connection, product.getCategory());
                    optionalNewCategory.ifPresent(product::setCategory);
                }
                productRepository.save(connection, product);
                connection.commit();
                System.out.println("El producto ha sido guardado");
            } else {
                throw new ProductNotFoundException("El producto ya existe");
            }
        } catch (SQLException | InvalidProductException | ProductNotFoundException e) {
            // Como necesitamos hacer el rollback (limpieza), tenemos que hacer el catch de todas las excepciones,
            // aunque igualmente se relanzan para que el error llegue a la vista y lo conozca el usuario,
            // es decir, no romper el flujo de manejo de errores ni ocultar el problema.
            if (connection != null) {
                connection.rollback();
            }
            throw e;
        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar la conexión");
                }
            }
        }
    }

    public void deleteProduct(Long id) throws ProductNotFoundException, SQLException {
        Connection connection = null;

        try {
            connection = ConnectionPool.getConnection();
            connection.setAutoCommit(false);

            Optional<Product> optionalProduct = productRepository.findById(id);
            if (optionalProduct.isPresent()) {
                productRepository.delete(connection, id);
                connection.commit();
                System.out.println("El producto fue eliminado...");
            } else {
                throw new ProductNotFoundException("El producto que desea eliminar no existe");
            }
        } catch (SQLException | ProductNotFoundException e) {
            if (connection != null) {
                connection.rollback();
            }
            throw e;
        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar la conexión");
                }
            }
        }
    }

    public void updateProduct(Product product) throws ProductNotFoundException, InvalidProductException, SQLException {
        Connection connection = null;

        try {
            connection = ConnectionPool.getConnection();
            connection.setAutoCommit(false);

            ProductValidator.validate(product);

            Optional<Product> optionalProduct = ((ProductRepositoryServices) productRepository)
                    .getProductDAO().findById(connection, product.getId());
            if (optionalProduct.isPresent()) {

                Optional<Category> optionalCategory = ((ProductRepositoryServices) productRepository)
                        .getCategoryDAO().findCategoryByName(connection, product.getCategory().getName());

                if (optionalCategory.isPresent()) {
                    product.setCategory(optionalCategory.get());
                } else {
                    Optional<Category> optionalNewCategory = ((ProductRepositoryServices) productRepository)
                            .getCategoryDAO().save(connection, product.getCategory());
                    optionalNewCategory.ifPresent(product::setCategory);
                }
                productRepository.update(connection, Optional.of(product));
                connection.commit();
                System.out.println("El producto fue actualizado...");

            } else {
                throw new ProductNotFoundException("El producto que desea actualizar no existe");
            }
        } catch (SQLException | InvalidProductException | ProductNotFoundException e) {
            if (connection != null) {
                connection.rollback();
            }
            throw e;
        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar la conexión");
                }
            }
        }
    }
}
