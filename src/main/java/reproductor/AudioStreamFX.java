package com.mycompany.proyectomusicareproductor;

import javafx.application.Platform;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import java.util.function.Consumer;

public class AudioStreamFX {

    private MediaPlayer mediaPlayer;
    private Consumer<Double> progresoCallback;

    public void setProgresoCallback(Consumer<Double> progresoCallback) {
        this.progresoCallback = progresoCallback;
    }

    public void reproducir(String url) {

        Platform.runLater(() -> {
            try {
                detenerDirecto();

                Media media = new Media(url);
                mediaPlayer = new MediaPlayer(media);
                mediaPlayer.setVolume(1.0);

                mediaPlayer.setOnReady(() -> {
                    mediaPlayer.play();
                    System.out.println("YA SONANDO: " + url);
                });

                mediaPlayer.currentTimeProperty().addListener((obs, viejo, nuevo) -> {
                    Duration total = mediaPlayer.getTotalDuration();

                    if (total != null && total.toMillis() > 0) {
                        double progreso = nuevo.toMillis() / total.toMillis();

                        if (progresoCallback != null) {
                            progresoCallback.accept(progreso);
                        }
                    }
                });

            } catch (Exception e) {
                System.out.println("Error FX audio: " + e.getMessage());
            }
        });
    }

    private void detenerDirecto() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
            mediaPlayer = null;
        }
    }

    public void detener() {
        Platform.runLater(() -> detenerDirecto());
    }

    public void pausar() {
        Platform.runLater(() -> {
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
        });
    }

    public void reanudar() {
        Platform.runLater(() -> {
            if (mediaPlayer != null) {
                mediaPlayer.play();
            }
        });
    }
   public void saltarA(double progreso) {
    Platform.runLater(() -> {
        if (mediaPlayer != null) {
            javafx.util.Duration total = mediaPlayer.getTotalDuration();

            if (total != null && total.toMillis() > 0) {
                mediaPlayer.seek(total.multiply(progreso));
            }
        }
    });
}
}