package com.jmunoz.product.persistence;

import com.jmunoz.category.model.Category;
import com.jmunoz.category.persistence.CategoryDAO;
import com.jmunoz.product.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Las excepciones las relanzamos a una capa de servicio.
// Cada méto-do recibe la conexión para garantizar una única transacción para múltiples operaciones en BD.
// Si la conexión fuese un atributo de la clase, cada instancia de DAO tendría su propia conexión y, por tanto,
// cada operación usaría su propia transacción separada.
public class ProductDAO {

    private final CategoryDAO categoryDAO;

    public ProductDAO(CategoryDAO categoryDAO) {
        this.categoryDAO = categoryDAO;
    }

    public Product save(Connection connection, Product product) throws SQLException {
        String sql = "INSERT INTO products (name, price, stock, category_id) " +
                "VALUES (?, ?, ?, ?)";

        try (
                // Traemos el último id generado.
                // Esta forma de hacerlo funciona en PostgreSQL, en MySQL... en todos los motores.
                PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getStock());
            statement.setLong(4, product.getCategory().getId());

            // El insert devuelve un entero con las filas afectadas.
            int rows = statement.executeUpdate();

            // Esta es la segunda forma de obtener un id recién generado.
            if (rows > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        product.setId(generatedKeys.getLong(1));
                        System.out.println("Producto generado correctamente...");
                    }
                }
            }
        }

        return product;
    }

    public void update(Connection connection, Product product) throws SQLException {
        String sql = "UPDATE products SET name = ?, price = ?, stock = ?, category_id = ? " +
                "WHERE id = ?";

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getStock());
            statement.setLong(4, product.getCategory().getId());
            statement.setLong(5, product.getId());

            int rows = statement.executeUpdate();
            showMessage(rows,
                    "Producto actualizado correctamente...",
                    "No se encontró el producto a actualizar...");

        }
    }

    public void delete(Connection connection, long id) throws SQLException {
        String sql = "DELETE FROM products WHERE id = ?";

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setLong(1, id);

            int rows = statement.executeUpdate();
            showMessage(rows,
                    "Producto eliminado correctamente...",
                    "No se encontró el producto a eliminar...");

        }
    }

    public boolean existsById(Connection connection, Long id) throws SQLException {
        if (id == null) return false;

        String sql = "SELECT 1 FROM products WHERE id = ? FETCH FIRST ROW ONLY";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return true;
                }
            }
        }

        return false;
    }

    public List<Product> findAll(Connection connection) throws SQLException {
        String sql = "SELECT p.id, p.name, p.price, p.stock, p.category_id, c.name as category_name " +
                "FROM products p INNER JOIN categories c ON p.category_id = c.id";
        List<Product> products = new ArrayList<>();

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();
        ) {

            while (resultSet.next()) {
                Product product = mapResult(resultSet);
                products.add(product);
            }

        }

        return products;
    }

    public Optional<Product> findById(Connection connection, Long id) throws SQLException {
        String sql = "SELECT p.id, p.name, p.price, p.stock, p.category_id, c.name as category_name " +
                "FROM products p INNER JOIN categories c ON p.category_id = c.id " +
                "WHERE p.id = ?";

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapResult(resultSet));
                }
            }
        }

        return Optional.empty();
    }

    public List<Product> findByCategoryId(Connection connection, Long categoryId) throws SQLException {
        String sql = "SELECT p.id, p.name, p.price, p.stock, p.category_id, c.name as category_name " +
                "FROM products p INNER JOIN categories c ON p.category_id = c.id " +
                "WHERE p.category_id = ?";
        List<Product> products = new ArrayList<>();

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setLong(1, categoryId);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    products.add(mapResult(resultSet));
                }
            }
        }

        return products;
    }

    private static Product mapResult(ResultSet resultSet) throws SQLException {
        Long idCategory = resultSet.getLong("category_id");
        String nameCategory = resultSet.getString("category_name");
        Category category = new Category(idCategory, nameCategory);

        Product product = new Product(
                // Indicamos los nombres de las columnas.
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getDouble("price"),
                resultSet.getInt("stock"),
                category
        );

        return product;
    }

    private static void showMessage(int rows, String messageOk, String messageError) {
        if (rows > 0) {
            System.out.println(messageOk);
        } else if (!messageError.isBlank()) {
            System.out.println(messageError);
        }
    }
}
