package com.jmunoz.sec10;

import com.jmunoz.sec10.singleton.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class Lec04ConexionSingleton {

    static void main() throws SQLException {
        // Usando el patrón singleton, las tres conexiones son la misma,
        // es decir, misma dirección de memoria.
        Connection c1 = DatabaseConnection.getInstance().getConnection();
        Connection c2 = DatabaseConnection.getInstance().getConnection();
        Connection c3 = DatabaseConnection.getInstance().getConnection();

        System.out.println("C1: " + c1);
        System.out.println("C2: " + c2);
        System.out.println("C3: " + c3);
    }
}
