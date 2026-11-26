package com.example.listamiguelangel;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

        videojuegos.add(new Videojuego("Minecraft", "PC",
                "https://picsum.photos/id/1011/300/300"));

        videojuegos.add(new Videojuego("The Legend of Zelda", "Nintendo Switch",
                "https://picsum.photos/id/1015/300/300"));

        videojuegos.add(new Videojuego("Super Mario Kart 8 Deluxe", "Nintendo Switch",
                "https://picsum.photos/id/1016/300/300"));

        videojuegos.add(new Videojuego("Fortnite", "PC",
                "https://picsum.photos/id/1020/300/300"));

        videojuegos.add(new Videojuego("GTA V", "PC",
                "https://picsum.photos/id/1024/300/300"));

        videojuegos.add(new Videojuego("FIFA", "PlayStation",
                "https://picsum.photos/id/1025/300/300"));

        videojuegos.add(new Videojuego("Pokémon", "Nintendo Switch",
                "https://picsum.photos/id/1035/300/300"));

        videojuegos.add(new Videojuego("Dead by Daylight", "PC",
                "https://picsum.photos/id/1039/300/300"));

        listaVideojuegos.setLayoutManager(
                new LinearLayoutManager(this));

        // Añadir separadores entre los videojuegos
        listaVideojuegos.addItemDecoration(
                new DividerItemDecoration(
                        this, LinearLayoutManager.VERTICAL));

        adaptador = new VideojuegoAdapter(videojuegos, this);
        listaVideojuegos.setAdapter(adaptador);
    }
}