package com.example.listamiguelangel;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.DividerItemDecoration;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private static final String URL_LISTAR =
            "http://10.0.2.2/api/listar.php";

    private ArrayList<Pelicula> peliculas;
    private PeliculaAdapter adaptador;
    private RequestQueue cola;
    private CircularProgressIndicator progreso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        progreso = findViewById(R.id.progreso);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recyclerView.addItemDecoration(new DividerItemDecoration(
                this, DividerItemDecoration.VERTICAL));

        peliculas = new ArrayList<>();
        adaptador = new PeliculaAdapter(peliculas);
        recyclerView.setAdapter(adaptador);

        cola = Volley.newRequestQueue(this);
        cargarPeliculas();
    }
    private void cargarPeliculas() {

        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET, URL_LISTAR, null,

                respuesta -> {
                    progreso.setVisibility(View.GONE);
                    rellenarLista(respuesta);
                },

                error -> {
                    progreso.setVisibility(View.GONE);

                    Log.e("MainActivity", "Error de conexión", error);

                    Toast.makeText(this,
                            "No se ha podido conectar con el servidor",
                            Toast.LENGTH_LONG).show();
                });

        progreso.setVisibility(View.VISIBLE);
        cola.add(peticion);
    }
    private void rellenarLista(JSONArray array) {

        peliculas.clear();

        try {
            for (int i = 0; i < array.length(); i++) {

                JSONObject objeto = array.getJSONObject(i);

                int id = objeto.getInt("id");
                String titulo = objeto.getString("titulo");
                String anio = objeto.getString("anio");
                String imagen = objeto.getString("imagen");

                peliculas.add(new Pelicula(id, titulo, anio, imagen));
            }

        } catch (JSONException e) {

            Log.e("MainActivity", "Error al leer el JSON", e);

            Toast.makeText(this,
                    "Error al cargar las películas",
                    Toast.LENGTH_LONG).show();
        }

        adaptador.notifyDataSetChanged();
    }
}