package com.mycompany.proyectomusicareproductor.servicio;

import com.mycompany.proyectomusicareproductor.AudioStreamFX;
import java.io.File;
import java.util.function.Consumer;

public class ReproductorLocalService {

    private AudioStreamFX audio = new AudioStreamFX();

    public void reproducir(String rutaArchivo) {
        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            System.out.println("No existe el archivo: " + rutaArchivo);
            return;
        }

        audio.reproducir(archivo.toURI().toString());
    }

    public void pausar() {
        audio.pausar();
    }

    public void reanudar() {
        audio.reanudar();
    }

    public void detener() {
        audio.detener();
    }

    public void setProgresoCallback(Consumer<Double> callback) {
        audio.setProgresoCallback(callback);
    }
     public void saltarA(double progreso) {
    audio.saltarA(progreso);
    }
}