package com.jmunoz.sec10;

import com.jmunoz.sec10.db.ConnectionDB;

import java.sql.Connection;
import java.sql.SQLException;

public class Lec03MultiplesConexiones {

    static void main() throws SQLException {
        // Cada llamada genera una nueva conexión (diferentes direcciones de memoria),
        // lo que no es una buena práctica.
        Connection c1 = ConnectionDB.connection();
        Connection c2 = ConnectionDB.connection();
        Connection c3 = ConnectionDB.connection();

        System.out.println("C1: " + c1);
        System.out.println("C2: " + c2);
        System.out.println("C3: " + c3);
    }
}
