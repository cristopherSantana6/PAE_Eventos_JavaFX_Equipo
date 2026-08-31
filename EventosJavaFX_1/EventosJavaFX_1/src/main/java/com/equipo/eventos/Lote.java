package com.equipo.eventos;

public class Lote {
    private final String codigo;
    private final String productor;
    private final double peso;
    private final String calidad;

    public Lote(String codigo, String productor, double peso, String calidad) {
        this.codigo = codigo;
        this.productor = productor;
        this.peso = peso;
        this.calidad = calidad;
    }

    public String getCodigo() { return codigo; }
    public String getProductor() { return productor; }
    public double getPeso() { return peso; }
    public String getCalidad() { return calidad; }
}
