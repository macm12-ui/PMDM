package com.example.listamiguelangel;

public class Videojuego {

    private String nombre;
    private String plataforma;
    private String imagen;

    public Videojuego(String nombre, String plataforma, String imagen) {
        this.nombre = nombre;
        this.plataforma = plataforma;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getImagen() {
        return imagen;
    }
}
