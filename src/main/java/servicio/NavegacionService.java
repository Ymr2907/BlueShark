package com.mycompany.proyectomusicareproductor.servicio;

import javax.swing.JFrame;

public class NavegacionService {

    public void abrirVentana(JFrame actual, JFrame nueva) {
        nueva.setVisible(true);
        nueva.setLocationRelativeTo(null);
        actual.dispose();
    }
}