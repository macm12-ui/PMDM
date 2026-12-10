package com.example.listamiguelangel;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.DividerItemDecoration;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import com.android.volley.DefaultRetryPolicy;

public class MainActivity extends AppCompatActivity {

    private static final String URL_LISTAR =
            "http://10.0.2.2/api/listar.php";

    private ArrayList<Pelicula> peliculas;
    private PeliculaAdapter adaptador;
    private RequestQueue cola;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recyclerView.addItemDecoration(
                new DividerItemDecoration(this,
                        DividerItemDecoration.VERTICAL));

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
                    rellenarLista(respuesta);
                },
                error -> {
                    Log.e("MainActivity", "Error de conexión", error);

                    Toast.makeText(this,
                            "No se ha podido conectar con el servidor",
                            Toast.LENGTH_SHORT).show();
                });

        peticion.setRetryPolicy(new DefaultRetryPolicy(
                15000,
                1,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {

        peliculas.clear();

        try {
            for (int i = 0; i < array.length(); i++) {

                JSONObject objeto = array.getJSONObject(i);

                String titulo = objeto.getString("titulo");
                String anio = objeto.getString("anio");
                String imagen = objeto.getString("imagen");

                Pelicula pelicula = new Pelicula(titulo, anio, imagen);

                peliculas.add(pelicula);
            }

        } catch (JSONException e) {
            Log.e("MainActivity", "Error al leer JSON", e);

            Toast.makeText(this,
                    "Error al cargar las películas",
                    Toast.LENGTH_SHORT).show();
        }

        adaptador.notifyDataSetChanged();
    }
}