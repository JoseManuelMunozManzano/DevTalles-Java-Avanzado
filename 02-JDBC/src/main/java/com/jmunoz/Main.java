package com.jmunoz;

import com.jmunoz.category.model.Category;
import com.jmunoz.category.persistence.CategoryDAO;
import com.jmunoz.db.ConnectionPool;
import com.jmunoz.product.controller.ProductController;
import com.jmunoz.product.exceptions.InvalidProductException;
import com.jmunoz.product.interfaces.ProductRepository;
import com.jmunoz.product.repository.ProductRepositoryServices;
import com.jmunoz.product.service.ProductService;
import com.jmunoz.product.view.ProductView;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {

    static void main() {

        // Esto es solo para validar que el pool de conexiones está bien creado.
//        validateConnection();

        // Esto es solo para validar que funciona la parte de CategoryDAO
//        validateCategoryDAO();

        try {
            CategoryDAO categoryDAO = new CategoryDAO();
            ProductRepository productRepository = new ProductRepositoryServices(categoryDAO);
            ProductService productService = new ProductService(productRepository);
            ProductController controller = new ProductController(productService);
            ProductView view = new ProductView(controller);
            view.showMenu();
        } catch (SQLException | InvalidProductException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void validateCategoryDAO() {
        try (Connection connection = ConnectionPool.getConnection()) {
            System.out.println("Conectado a BD!");

            // Prueba de CategoryDAO
            CategoryDAO categoryDAO = new CategoryDAO();
            System.out.println("\n--- Probando CategoryDAO ---");

            // 1. Guardar Categorías
            System.out.println("Guardando categorías...");

            Category comidas = new Category(null, "Comidas");
            Category libros = new Category(null, "Libros");

            categoryDAO.save(connection, comidas);
            categoryDAO.save(connection, libros);

            // 2. Listar todas las categorías
            System.out.println("\nListando todas las categorías");
            List<Category> allCategories = categoryDAO.findAll(connection);
            allCategories.forEach(System.out::println);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionPool.closePool();
        }
    }

    private static void validateConnection() {
        try (Connection connection = ConnectionPool.getConnection()) {
            System.out.println("Conectado a BD!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionPool.closePool();
        }
    }
}
