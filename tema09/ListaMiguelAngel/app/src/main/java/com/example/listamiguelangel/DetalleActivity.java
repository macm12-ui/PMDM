package com.example.listamiguelangel;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;
import org.json.JSONException;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";

    private int id;
    private ImageView imgDetalle;
    private TextView txtTituloDetalle;
    private TextView txtAnioDetalle;
    private RequestQueue cola;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        toolbar.setNavigationOnClickListener(v -> finish());

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Detalle de la película");
        }

        imgDetalle = findViewById(R.id.imgDetalle);
        txtTituloDetalle = findViewById(R.id.txtTituloDetalle);
        txtAnioDetalle = findViewById(R.id.txtAnioDetalle);

        id = getIntent().getIntExtra(EXTRA_ID, -1);

        cola = Volley.newRequestQueue(this);

        cargarDetalle();
    }

    private void cargarDetalle() {

        String url = Uri.parse("http://10.0.2.2/api/ver.php")
                .buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build().toString();

        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET, url, null,

                respuesta -> {
                    try {
                        String titulo = respuesta.getString("titulo");
                        String anio = respuesta.getString("anio");
                        String imagen = respuesta.getString("imagen");

                        txtTituloDetalle.setText(titulo);
                        txtAnioDetalle.setText(anio);

                        Glide.with(this)
                                .load(imagen)
                                .into(imgDetalle);

                        if (getSupportActionBar() != null) {
                            getSupportActionBar().setTitle(titulo);
                        }

                    } catch (JSONException e) {
                        Log.e("DetalleActivity", "Error al leer JSON", e);
                    }
                },

                error -> {
                    Log.e("DetalleActivity", "Error de conexión", error);

                    Toast.makeText(this,
                            "No se ha podido conectar con el servidor",
                            Toast.LENGTH_LONG).show();
                });

        cola.add(peticion);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}