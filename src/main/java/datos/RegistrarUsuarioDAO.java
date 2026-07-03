package com.mycompany.proyectomusicareproductor.datos;

import com.mycompany.proyectomusicareproductor.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegistrarUsuarioDAO {

    public boolean registrar(Usuario usuario) {

        String sql = "INSERT INTO usuarios (correo, contrasena) VALUES (?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getCorreo());
            ps.setString(2, usuario.getContrasena());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }
}