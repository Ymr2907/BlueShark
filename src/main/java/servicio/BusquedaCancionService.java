package com.mycompany.proyectomusicareproductor.servicio;
import com.mycompany.proyectomusicareproductor.modelo.Cancion;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class BusquedaCancionService {

    public List<Cancion> buscar(String termino) throws Exception {

        List<Cancion> canciones = new ArrayList<>();

        String apiUrl =
                "https://itunes.apple.com/search?term="
                + URLEncoder.encode(termino, "UTF-8")
                + "&entity=song&limit=10";

        URL url = new URL(apiUrl);

        BufferedReader br = new BufferedReader(
                new InputStreamReader(url.openStream())
        );

        StringBuilder respuesta = new StringBuilder();
        String linea;

        while ((linea = br.readLine()) != null) {
            respuesta.append(linea);
        }

        JSONObject json = new JSONObject(respuesta.toString());
        JSONArray resultados = json.getJSONArray("results");

        for (int i = 0; i < resultados.length(); i++) {
            JSONObject item = resultados.getJSONObject(i);

            canciones.add(new Cancion(
                    item.getString("trackName"),
                    item.getString("artistName"),
                    item.getString("previewUrl"),
                    item.getString("artworkUrl100")
            ));
        }

        return canciones;
    }
}