package com.jmunoz.sec10.db;

import com.jmunoz.config.AppConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Ojo, cada llamada genera una nueva conexión. Esto NO es una buena práctica.
// Ver el paquete singleton.
public class ConnectionDB {

    public static Connection connection() throws SQLException {
        AppConfig config = new AppConfig("sec10");

        String url = config.getRequired("database.url");
        String user = config.getRequired("database.user");
        String password = config.getRequired("database.password");

        return DriverManager.getConnection(url, user, password);
    }
}
