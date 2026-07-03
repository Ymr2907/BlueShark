package com.mycompany.proyectomusicareproductor.datos;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection conectar() {

        try {
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/blueshark";
            String usuario = "postgres";
            String contrasena = "Martin3z";

            return DriverManager.getConnection(url, usuario, contrasena);

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}