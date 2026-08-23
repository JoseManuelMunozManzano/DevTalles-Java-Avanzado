package com.jmunoz.sec10.singleton;

import com.jmunoz.config.AppConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// La primera llamada crea una instancia.
// Siguientes llamadas recuperarán la misma instancia.
// Es decir, solo hay una conexión para to-do el programa.
public class DatabaseConnection {

    // Esta variable va a guardar la única instancia activa.
    private static DatabaseConnection instance;

    // Esta es nuestra variable de tipo Connection.
    private final Connection connection;

    // No permitimos una llamada al constructor (generar nuevas instancias) desde fuera.
    // Desde fuera, solo podemos usar getInstance().
    private DatabaseConnection() throws SQLException {
        AppConfig config = new AppConfig("sec10");

        String url = config.getRequired("database.url");
        String user = config.getRequired("database.user");
        String password = config.getRequired("database.password");

        this.connection = DriverManager.getConnection(url, user, password);
        System.out.println("Conectado...");
    }

    // Solo creamos una instancia la primera vez, o si la conexión está cerrada.
    // Las siguientes veces, devolvemos la instancia.
    //
    // ¿Qué sucede en un entorno donde tenemos dos hilos y ambos llaman a getInstance() al mismo tiempo?
    // Se crearán dos instancias, rompiendo el patrón singleton.
    // Para evitar este problema, es para lo que se añade syncronized, para transformar el méto-do
    // en un recurso compartido.
    public static synchronized DatabaseConnection getInstance() throws SQLException {
        if (instance == null || instance.connection.isClosed()) {
            instance = new DatabaseConnection();
        }

        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
