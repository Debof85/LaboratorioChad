package com.laboratoriochad.modelo;

public abstract class Experimento {
    protected String nombre;
    protected int duracionMin;
    protected boolean exito; // true = éxito, false = fallo

    public Experimento(String nombre, int duracionMin, boolean exito) {
        this.nombre = nombre;
        this.duracionMin = duracionMin;
        this.exito = exito;
    }

    public String getNombre() { return nombre; }
    public int getDuracionMin() { return duracionMin; }
    public boolean isExito() { return exito; }

    public abstract String mostrarInfo();
}
