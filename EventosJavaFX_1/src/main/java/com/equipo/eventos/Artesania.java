package com.equipo.eventos;

public class Artesania {
    private final String codigo,nombre,categoria;
    private final double precio;
    private final String imagen;

    public Artesania(String codigo,String nombre,double precio,String categoria,String imagen){
        this.codigo=codigo; this.nombre=nombre; this.precio=precio; this.categoria=categoria; this.imagen=imagen;
    }
    public String getCodigo(){return codigo;}
    public String getNombre(){return nombre;}
    public double getPrecio(){return precio;}
    public String getCategoria(){return categoria;}
    public String getImagen(){return imagen;}
}
