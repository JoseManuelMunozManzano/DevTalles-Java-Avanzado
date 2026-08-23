package com.jmunoz.sec13.jdbc;

import java.sql.Connection;
import java.sql.SQLException;

// En esta clase también vamos a ver otro ejemplo de manejo de transacciones.
public class PersonService {

    public void savePerson(Person person) throws SQLException {
        Connection connection = null;

        try {
            connection = ConnectionPool.getConnection();
            connection.setAutoCommit(false);

            PersonDAO personDAO = new PersonDAO(connection);
            personDAO.save(person);
            connection.commit();

        } catch (SQLException e) {
            if (connection != null) {
                connection.rollback();
            }
            System.out.println(e.getMessage());
            throw e;
        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar la conexión...");
                }
            }
        }
    }

    public Person findPersonById(int id) throws SQLException {
        try (Connection connection = ConnectionPool.getConnection()) {
            PersonDAO personDAO = new PersonDAO(connection);
            return personDAO.findById(id);
        }
    }
}
