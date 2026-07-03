package com.mycompany.proyectomusicareproductor.servicio;

import javafx.application.Platform;

public class JavaFXService {

    private static boolean iniciado = false;

    public static void iniciar() {
        try {
            if (!iniciado) {
                Platform.startup(() -> {});
                Platform.setImplicitExit(false);
                iniciado = true;
            }
        } catch (IllegalStateException e) {
            iniciado = true;
        }
    }
}