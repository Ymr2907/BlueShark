package com.mycompany.proyectomusicareproductor.servicio;

import java.awt.Image;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class ImagenService {

    public void cargarPortada(String urlPortada, JLabel label) {

        try {
            Image imagen = ImageIO.read(new URL(urlPortada));

            Image imagenEscalada = imagen.getScaledInstance(
                    label.getWidth(),
                    label.getHeight(),
                    Image.SCALE_SMOOTH
            );

            label.setIcon(new ImageIcon(imagenEscalada));

        } catch (Exception e) {
            label.setIcon(null);
            System.out.println("Error al cargar portada: " + e.getMessage());
        }
    }
}