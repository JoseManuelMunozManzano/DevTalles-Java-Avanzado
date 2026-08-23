package com.jmunoz.sec10;

import com.jmunoz.sec10.db.ConnectionDB;

import java.sql.Connection;
import java.sql.SQLException;

public class Lec01EjemploConexion {
    static void main() {
        System.out.println("Intentando conectar a la base de datos");

        try(Connection connection = ConnectionDB.connection()) {
            System.out.println("Conectados...");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
