package com.jmunoz.sec11.product;

import com.jmunoz.sec11.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// No se usa esta clase, es solo para ver el cambio a la hora de obtener la conexión.
// Comparar con ProductDAO de sec10
public class ProductDAODos {

    // Hacemos este ajuste con respecto a ProductDAO
    private Connection getConnection() throws SQLException {
        return ConnectionPool.getConnection();
    }

    public void save(Product product) {
        String sql = "INSERT INTO products (name, price, stock) " +
                "VALUES (?, ?, ?)";

        // Esta estructura es básica.
        // Cuando queramos hacer una consulta nos tendremos que conectar,
        // y la conexión se cierra cuando terminamos.
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getStock());

            // El insert devuelve un entero con las filas afectadas.
            int rows = statement.executeUpdate();
            showMessage(rows, "Producto insertado correctamente...", "");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void update(Product product) {
        String sql = "UPDATE products SET name = ?, price = ?, stock = ? " +
                "WHERE id = ?";

        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getStock());
            statement.setLong(4, product.getId());

            int rows = statement.executeUpdate();
            showMessage(rows,
                    "Producto actualizado correctamente...",
                    "No se encontró el producto a actualizar...");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void delete(long id) {
        String sql = "DELETE FROM products WHERE id = ?";

        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setLong(1, id);

            int rows = statement.executeUpdate();
            showMessage(rows,
                    "Producto eliminado correctamente...",
                    "No se encontró el producto a eliminar...");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Product> findAll() {
        String sql = "SELECT * FROM products";
        List<Product> products = new ArrayList<>();

        try (
                Connection connection = getConnection();
                // Esto es posible en un SELECT, pero lo vamos a evitar igualmente
                // Statement statement = connection.createStatement();
                // ResultSet resultSet = statement.executeQuery(sql);
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();
        ) {

            while (resultSet.next()) {
                Product product = mapResult(resultSet);
                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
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
