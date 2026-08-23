package com.jmunoz.sec11.product;

import com.jmunoz.sec11.category.Category;
import com.jmunoz.sec11.category.CategoryDAO;
import com.jmunoz.sec11.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ProductService {

    public void saveProductWithCategory(Product product, Category category) throws SQLException {
        Connection connection = null;

        try {
            connection = ConnectionPool.getConnection();
            // Esta propiedad de la conexión por defecto es true.
            // setAutocommit(true), que es el valor por defecto, quiere decir que cada operación en BD es atómica.
            // setAutocommit(false) habilita la transaccionalidad. Vamos a guardar el producto
            //    y la categoría como una unidad. Si no se guarda una de las dos hacemos rollback.
            connection.setAutoCommit(false);

            // Tenemos que pasar la misma conexión a ambos DAO.
            // Recordar que estamos en un pool de conexiones y, si no tenemos cuidado,
            // nos pueden tocar dos conexiones distintas.
            CategoryDAO categoryDAO = new CategoryDAO(connection);
            ProductDAO productDAO = new ProductDAO(connection);

            Category newCategory = categoryDAO.save(category);
            product.setCategory(newCategory);
            productDAO.save(product);

            // Si to-do va bien, confirmamos los cambios hechos en BD.
            // Aquí es donde tenemos que tener claro que la conexión de category y product tiene que ser la misma.
            // Si no, ¿a qué estamos haciendo commit?
            connection.commit();
        } catch (SQLException e) {
            // Si ocurre un error de conexión elevamos la excepción (el throws del méto-do)
            // Y siempre retrotraemos los cambios.
            if (connection != null) {
                connection.rollback();
            }
            System.out.println(e.getMessage());

            // Relanzamos el problema hacia un controlador (si lo tuviéramos), y el controlador
            // lo relanzaría a la vista, para mostrar el error.
            throw e;
        } finally {
            // Con finally, pase lo que pase, vuelvo a establecer la conexión como autoCommit a true
            // y cierro la conexión.
            if (connection != null) {
                // Uso el try para, si falla algo al cerrar la conexión, no se relance (entra al catch)
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar la conexión...");
                    // Notar que aquí no hacemos throw.
                    // Esto es porque si hemos tenido un caso correcto no queremos relanzar la excepción
                    // porque parecerá que la transacción no se hizo bien.
                }
            }
        }
    }

    public void updateProduct(Product product) throws SQLException {
        Connection connection = null;

        try {
            connection = ConnectionPool.getConnection();
            connection.setAutoCommit(false);

            ProductDAO productDAO = new ProductDAO(connection);
            productDAO.update(product);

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

    public void deleteProduct(Long id) throws SQLException {
        Connection connection = null;

        try {
            connection = ConnectionPool.getConnection();
            connection.setAutoCommit(false);

            ProductDAO productDAO = new ProductDAO(connection);
            productDAO.delete(id);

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

    // Las operaciones de lectura, que no modifican datos en BD
    // no hace falta que vayan con transaccionalidad.
    public List<Product> findProducts() throws SQLException {
        try (Connection connection = ConnectionPool.getConnection()) {

            ProductDAO productDAO = new ProductDAO(connection);
            return productDAO.findAll();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}
