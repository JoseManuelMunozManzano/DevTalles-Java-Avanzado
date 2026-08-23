package com.jmunoz.sec11;

import com.jmunoz.sec11.category.Category;
import com.jmunoz.sec11.pool.ConnectionPool;
import com.jmunoz.sec11.product.Product;
import com.jmunoz.sec11.product.ProductDAO;
import com.jmunoz.sec11.product.ProductService;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Lec01PoolConexiones {

    static void main() throws SQLException {

        // Ejemplo primario antes de construir ProductService.
//        exampleWithoutService();


        ProductService service = new ProductService();
        Product product = new Product("Gears Of Wars", 9.99, 7);
        Category category = new Category("Videojuegos".trim().toUpperCase());

        try {
            // Alta de producto y categoría.
//            service.saveProductWithCategory(product, category);

            // Eliminar un producto (sé que existe el 2, pero solo va a existir una vez :D)
//            service.deleteProduct(2L);

            // Actualizar un producto (sé que existe este producto con id 3 y su categoría es 4)
            Category category1 = new Category(4L, "Videojuegos".trim().toUpperCase());
            Product productToUpdate = new Product(3L, "Gears Of Wars", 9.99, 2, category1);
            service.updateProduct(productToUpdate);

            // Listar todos los productos.
            List<Product> productList = service.findProducts();
            productList.forEach(System.out::println);

        } catch (SQLException e) {
            System.out.println("Error " + e.getMessage());
        }


    }

    // Ejemplo primario antes de construir ProductService.
    private static void exampleWithoutService() {
        try (Connection connection = ConnectionPool.getConnection()) {
            ProductDAO dao = new ProductDAO(connection);

            Product product = new Product("Monitor LG 2026", 1210.00, 19);
            dao.save(product);

            List<Product> productList = dao.findAll();
            productList.forEach(System.out::println);
        } catch (SQLException e) {
            e.getMessage();
        }
    }
}
