package com.example.listamiguelangel;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;

public class PeliculaAdapter extends RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder> {

    private ArrayList<Pelicula> peliculas;

    public PeliculaAdapter(ArrayList<Pelicula> peliculas) {
        this.peliculas = peliculas;
    }

    @NonNull
    @Override
    public PeliculaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pelicula, parent, false);

        return new PeliculaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull PeliculaViewHolder holder, int position) {

        Pelicula pelicula = peliculas.get(position);

        holder.txtTitulo.setText(pelicula.getTitulo());
        holder.txtAnio.setText(pelicula.getAnio());

        Glide.with(holder.itemView.getContext())
                .load(pelicula.getImagen())
                .into(holder.imgPelicula);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetalleActivity.class);
            intent.putExtra(DetalleActivity.EXTRA_ID, pelicula.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return peliculas.size();
    }

    public static class PeliculaViewHolder extends RecyclerView.ViewHolder {

        ImageView imgPelicula;
        TextView txtTitulo;
        TextView txtAnio;

        public PeliculaViewHolder(@NonNull View itemView) {
            super(itemView);

            imgPelicula = itemView.findViewById(R.id.imgPelicula);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtAnio = itemView.findViewById(R.id.txtAnio);
        }
    }
}