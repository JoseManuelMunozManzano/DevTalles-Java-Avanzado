package com.jmunoz.sec11.category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


// Vamos a trabajar con un nuevo paradigma, en concreto con un atributo
// de tipo Connection que vamos a inicializar en el constructor.
public class CategoryDAO {

    private final Connection connection;

    public CategoryDAO(Connection connection) {
        this.connection = connection;
    }

    // Notar que devolvemos el id generado (RETURNING id). Esto hace falta en el servicio
    // para poder asignar al producto el id de esta categoría.
    // Ver ProductService en el paquete product.
    // NOTA: Esto se puede hacer así porque es PostgreSQL, pero no se podría hacer con MySQL.
    //      Más adelante veremos otra forma de conseguir esto mismo.
    public Category save(Category category) {
        String sql = "INSERT INTO categories (name) VALUES (?) RETURNING id";

        try (
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, category.getName());

            // Este executeQuery es tanto para ejecutar el insert como para obtener el id.
            // Es decir, ejecuta y obtiene un resultado.
            // Está en un try porque puede fallar.
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    long id = resultSet.getLong("id");
                    category.setId(id);;
                    System.out.println("Categoría creada correctamente...");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return category;
    }
}
