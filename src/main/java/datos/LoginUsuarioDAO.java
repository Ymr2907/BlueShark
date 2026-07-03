package com.mycompany.proyectomusicareproductor.datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginUsuarioDAO {

    public boolean iniciarSesion(String correo, String contrasena) {

        String sql = "SELECT id_usuario FROM usuarios WHERE correo = ? AND contrasena = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, correo);
            ps.setString(2, contrasena);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            System.out.println("Error al iniciar sesión: " + e.getMessage());
            return false;
        }
    }
}