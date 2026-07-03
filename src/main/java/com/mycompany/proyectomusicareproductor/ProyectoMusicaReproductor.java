package com.mycompany.proyectomusicareproductor;

public class ProyectoMusicaReproductor {

    public static void main(String[] args) {

        javafx.application.Platform.startup(() -> {});

        java.awt.EventQueue.invokeLater(() -> {
            Registro registro = new Registro();
            registro.setLocationRelativeTo(null);
            registro.setVisible(true);
        });
    }
}