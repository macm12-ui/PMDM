package com.example.listamiguelangel;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView listaVideojuegos;
    private ArrayList<Videojuego> videojuegos;
    private VideojuegoAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listaVideojuegos = findViewById(R.id.listaVideojuegos);

        videojuegos = new ArrayList<>();

        // Leer los videojuegos del archivo JSON
        try {
            JSONArray array = new JSONArray(leerRaw(R.raw.datos));

            for (int i = 0; i < array.length(); i++) {
                JSONObject objeto = array.getJSONObject(i);

                String nombre = objeto.getString("nombre");
                String plataforma = objeto.getString("plataforma");
                String imagen = objeto.getString("imagen");

                videojuegos.add(new Videojuego(nombre, plataforma, imagen));
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error al leer el JSON",
                    Toast.LENGTH_LONG).show();

            Log.e("MainActivity", "Error al leer datos.json", e);
        }

        listaVideojuegos.setLayoutManager(
                new LinearLayoutManager(this));

        // Añadir separadores entre los videojuegos
        listaVideojuegos.addItemDecoration(
                new DividerItemDecoration(
                        this, LinearLayoutManager.VERTICAL));

        adaptador = new VideojuegoAdapter(videojuegos, this);
        listaVideojuegos.setAdapter(adaptador);
    }

    private String leerRaw(int idRecurso) throws IOException {
        try (InputStream entrada = getResources().openRawResource(idRecurso);
             BufferedReader lector = new BufferedReader(
                     new InputStreamReader(entrada, StandardCharsets.UTF_8))) {

            StringBuilder texto = new StringBuilder();
            String linea;

            while ((linea = lector.readLine()) != null) {
                texto.append(linea).append('\n');
            }

            return texto.toString();
        }
    }
}