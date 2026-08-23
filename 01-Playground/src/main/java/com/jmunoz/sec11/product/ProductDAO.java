package com.jmunoz.sec11.product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Las excepciones las relanzamos a una capa de servicio.
public class ProductDAO {

    private final Connection connection;

    public ProductDAO(Connection connection) {
        this.connection = connection;
    }

    public void save(Product product) throws SQLException {
        String sql = "INSERT INTO products (name, price, stock, category_id) " +
                "VALUES (?, ?, ?, ?)";

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getStock());
            statement.setLong(4, product.getCategory().getId());

            // El insert devuelve un entero con las filas afectadas.
            int rows = statement.executeUpdate();
            showMessage(rows, "Producto insertado correctamente...", "");

        }
    }

    public void update(Product product) throws SQLException {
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

    public void delete(long id) throws SQLException {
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

    public List<Product> findAll() throws SQLException {
        String sql = "SELECT * FROM products";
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

    private static Product mapResult(ResultSet resultSet) throws SQLException {
        Product product = new Product(
                // Indicamos los nombres de las columnas.
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getDouble("price"),
                resultSet.getInt("stock")
        );
        return product;
    }

    private static void showMessage(int rows, String messageOk, String messageError) {
        if (rows > 0) {
            System.out.println(messageOk);
        } else if(!messageError.isBlank()) {
            System.out.println(messageError);
        }
    }
}
