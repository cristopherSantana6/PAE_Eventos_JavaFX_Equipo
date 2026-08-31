package com.equipo.eventos;

public class Lote {
    private String codigo;
    private String productor;
    private double peso;
    private String calidad;

    public Lote(String codigo, String productor, double peso, String calidad) {
        this.codigo=codigo; this.productor=productor; this.peso=peso; this.calidad=calidad;
    }
    public String getCodigo(){return codigo;}
    public String getProductor(){return productor;}
    public double getPeso(){return peso;}
    public String getCalidad(){return calidad;}
    public void setProductor(String productor){this.productor=productor;}
    public void setPeso(double peso){this.peso=peso;}
    public void setCalidad(String calidad){this.calidad=calidad;}
}
