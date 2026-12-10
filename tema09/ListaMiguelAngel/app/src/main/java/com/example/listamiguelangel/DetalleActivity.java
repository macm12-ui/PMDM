package com.example.listamiguelangel;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";

    private int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Detalle de la película");
        }

        id = getIntent().getIntExtra(EXTRA_ID, -1);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}