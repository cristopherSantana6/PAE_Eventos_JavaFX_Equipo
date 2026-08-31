package com.equipo.eventos;

public class Artesania {
    private final String codigo;
    private final String nombre;
    private final double precio;
    private final String categoria;

    public Artesania(String codigo, String nombre, double precio, String categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getCategoria() { return categoria; }
}
