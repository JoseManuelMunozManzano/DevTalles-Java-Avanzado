package com.jmunoz.sec12;

import com.jmunoz.sec12.pool.ConnectionPool;

import java.sql.*;

public class Lec01Student {

    static void main() {
        try (Connection connection = ConnectionPool.getConnection()) {
            // Para ejecutar un procedimiento almacenado se usa CALL
            // Para ejecutar una función almacenada se usa SELECT
            String sql = "SELECT * FROM find_By_Id_Students(?)";

            // Podemos usar tanto PreparedStatement como CallableStatement.
            // CallableStatement se utiliza para procedimientos más complejos y,
            // fundamentalmente, que devuelven valores en parámetros.
//            try (PreparedStatement statement = connection.prepareStatement(sql)) {
            try (CallableStatement statement = connection.prepareCall(sql)) {
                statement.setInt(1, 10); // Sé que existe el id 10
                ResultSet resultSet = statement.executeQuery();

                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String name = resultSet.getString("name");
                    String email = resultSet.getString("email");
                    Date birthDate = resultSet.getDate("birth_date");

                    System.out.println("ID: " + id);
                    System.out.println("Nombre: " + name);
                    System.out.println("Email: " + email);
                    System.out.println("Nacimiento: " + birthDate);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
