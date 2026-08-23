package com.jmunoz.sec13.jdbc;

import com.jmunoz.config.AppConfig;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionPool {

    private static final HikariDataSource dataSource;

    // El pool de conexiones se va a crear antes de que se ejecute el main.
    // Recordar que este bloque static es lo primero que se ejecuta, antes
    // incluso que el main()
    static {
        System.out.println("Bloque static...");

        AppConfig config = new AppConfig("sec13");

        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(config.getRequired("database.url"));
        hikariConfig.setUsername(config.getRequired("database.user"));
        hikariConfig.setPassword(config.getRequired("database.password"));

        hikariConfig.setMaximumPoolSize(Integer.parseInt(config.getRequired("datasource.max-active")));
        hikariConfig.setMinimumIdle(Integer.parseInt(config.getRequired("datasource.min-idle")));

        hikariConfig.setIdleTimeout(Long.parseLong(config.getRequired("datasource.idle-timeout")));
        hikariConfig.setConnectionTimeout(Long.parseLong(config.getRequired("datasource.connection-timeout")));

        hikariConfig.setLeakDetectionThreshold(Long.parseLong(config.getRequired("datasource.leak-detection-threshold")));

        dataSource = new HikariDataSource(hikariConfig);
    }

    // Devolvemos la conexión usando el dataSource.
    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public static void closePool() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            System.out.println("Connection Pool cerrado...");
        }
    }
}
