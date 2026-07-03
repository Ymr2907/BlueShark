package com.mycompany.proyectomusicareproductor.servicio;

import com.mycompany.proyectomusicareproductor.modelo.CancionLocal;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaLocalService {

    private final String carpeta =
            System.getProperty("user.home") + File.separator + "Downloads";

    public List<CancionLocal> obtenerPorGenero(String genero) {

        List<CancionLocal> canciones = new ArrayList<>();

        if (genero.equals("Rap")) {
            agregar(canciones, "Goosebumps", "Travis Scott", "Rap", "Goosebumps.mp3.mp3");
            agregar(canciones, "Too Many Nights", "Metro Boomin, Future", "Rap", "TooManyNights.mp3.mp3");
            agregar(canciones, "Field Trip", "Kanye West", "Rap", "FieldTrip.mp3.mp3");
        }

        if (genero.equals("Reggaeton")) {
            agregar(canciones, "Mameleee", "Artista local", "Reggaeton", "Mameleee.mp3.mp3");
            agregar(canciones, "Si No Me Lloran Vivo", "Artista local", "Reggaeton", "SiNoMeLloranVivo.mp3.mp3");
            agregar(canciones, "Amor Como Estas", "Artista local", "Reggaeton", "AmorComoEstas.mp3.mp3");
        }

        if (genero.equals("Yoshi")) {
            agregar(canciones, "Yoshi Cover", "IA Cover", "Yoshi", "YoshiCover.mp3.mp3");
            agregar(canciones, "Ajena Finn", "IA Cover", "Yoshi", "AjenaFinn.mp3.mp3");
            agregar(canciones, "Rosa Pastel Homero", "IA Cover", "Yoshi", "RosaPastelHomero.mp3.mp3");
            agregar(canciones, "Matraca Goku", "IA Cover", "Yoshi", "MatracaGoku.mp3.mp3");
        }

        return canciones;
    }

    private void agregar(List<CancionLocal> canciones, String nombre, String artista, String genero, String archivo) {

        File file = new File(carpeta, archivo);

        if (file.exists()) {
            canciones.add(new CancionLocal(nombre, artista, genero, file.getAbsolutePath()));
        } else {
            System.out.println("No existe: " + file.getAbsolutePath());
        }
    }
}