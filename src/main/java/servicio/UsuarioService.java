package com.mycompany.proyectomusicareproductor.servicio;

import com.mycompany.proyectomusicareproductor.datos.LoginUsuarioDAO;
import com.mycompany.proyectomusicareproductor.datos.RegistrarUsuarioDAO;
import com.mycompany.proyectomusicareproductor.modelo.Usuario;

public class UsuarioService {

    private RegistrarUsuarioDAO registrarDAO = new RegistrarUsuarioDAO();
    private LoginUsuarioDAO loginDAO = new LoginUsuarioDAO();

    public boolean registrar(String correo, String contrasena) {

        if (correo.isEmpty() || contrasena.isEmpty()) {
            return false;
        }

        Usuario usuario = new Usuario(correo, contrasena);

        return registrarDAO.registrar(usuario);
    }

    public boolean iniciarSesion(String correo, String contrasena) {

        if (correo.isEmpty() || contrasena.isEmpty()) {
            return false;
        }

        return loginDAO.iniciarSesion(correo, contrasena);
    }
}