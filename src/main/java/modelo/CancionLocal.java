package com.mycompany.proyectomusicareproductor.modelo;

public class CancionLocal {

    private String nombre;
    private String artista;
    private String genero;
    private String rutaArchivo;

    public CancionLocal(String nombre, String artista, String genero, String rutaArchivo) {
        this.nombre = nombre;
        this.artista = artista;
        this.genero = genero;
        this.rutaArchivo = rutaArchivo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getArtista() {
        return artista;
    }

    public String getGenero() {
        return genero;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }
}
