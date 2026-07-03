package com.mycompany.proyectomusicareproductor.servicio;

import com.mycompany.proyectomusicareproductor.AudioStreamFX;

public class AudioService {

    private AudioStreamFX motorAudio;

    public AudioService() {
        motorAudio = new AudioStreamFX();
    }

    public void reproducir(String url) {
        motorAudio.reproducir(url);
    }

    public void detener() {
        motorAudio.detener();
    }

    public void pausar() {
        motorAudio.pausar();
    }

    public void reanudar() {
        motorAudio.reanudar();
    }
}