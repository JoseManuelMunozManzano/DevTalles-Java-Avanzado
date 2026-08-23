package com.jmunoz.category.persistence;

import com.jmunoz.category.model.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Las excepciones las relanzamos a una capa de servicio.
// Cada méto-do recibe la conexión para garantizar una única transacción para múltiples operaciones en BD.
// Si la conexión fuese un atributo de la clase, cada instancia de DAO tendría su propia conexión y, por tanto,
// cada operación usaría su propia transacción separada.
public class CategoryDAO {

    public Optional<Category> save(Connection connection, Category category) throws SQLException {
        String sql = "INSERT INTO categories (name) VALUES (?)";

        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, category.getName());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        category.setId(generatedKeys.getLong(1));
                        System.out.println("Categoría creada correctamente...");
                        return Optional.of(category);
                    }
                }
            }
        }

        return Optional.empty();
    }

    public void update(Connection connection, Category category) throws SQLException {
        String sql = "UPDATE categories SET name = ? WHERE id = ?";

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, category.getName());
            statement.setLong(2, category.getId());

            int rows = statement.executeUpdate();
            showMessage(rows,
                    "Categoría actualizada correctamente...",
                    "No se encontró la categoría a actualizar...");

        }
    }

    public void delete(Connection connection, Long id) throws SQLException {
        String sql = "DELETE FROM categories WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);

            int rows = statement.executeUpdate();
            showMessage(rows,
                    "Categoría eliminada correctamente...",
                    "No se encontró la categoría a eliminar...");
        }
    }

    public List<Category> findAll(Connection connection) throws SQLException {
        String sql = "SELECT * FROM categories";
        List<Category> categories = new ArrayList<>();

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();
        ) {

            while (resultSet.next()) {
                Category category = mapResult(resultSet);
                categories.add(category);
            }

        }

        return categories;
    }

    public Optional<Category> findById(Connection connection, Long id) throws SQLException {
        String sql = "SELECT * FROM categories WHERE id = ?";

        try (
                PreparedStatement statement = connection.prepareStatement(sql)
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

    public Optional<Category> findCategoryByName(Connection connection, String categoryName) throws SQLException {
        String sql = "SELECT * FROM categories WHERE name = ?";

        try (
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, categoryName);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapResult(resultSet));
                }
            }
        }

        return Optional.empty();
    }

    private Category mapResult(ResultSet resultSet) throws SQLException {
        return new Category(
                resultSet.getLong("id"),
                resultSet.getString("name")
        );
    }

    private static void showMessage(int rows, String messageOk, String messageError) {
        if (rows > 0) {
            System.out.println(messageOk);
        } else if (!messageError.isBlank()) {
            System.out.println(messageError);
        }
    }
}
