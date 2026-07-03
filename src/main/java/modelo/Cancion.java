package com.mycompany.proyectomusicareproductor.modelo;

public class Cancion {

    private String nombre;
    private String artista;
    private String previewUrl;
    private String portadaUrl;

    public Cancion(String nombre, String artista, String previewUrl, String portadaUrl) {
        this.nombre = nombre;
        this.artista = artista;
        this.previewUrl = previewUrl;
        this.portadaUrl = portadaUrl;
    }

    public String getNombre() {
        return nombre;
    }

    public String getArtista() {
        return artista;
    }

    public String getPreviewUrl() {
        return previewUrl;
    }

    public String getPortadaUrl() {
        return portadaUrl;
    }
}