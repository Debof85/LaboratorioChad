package com.laboratoriochad.modelo;

public class ExperimentoQuimico extends Experimento {
    private String tipoReactivo;
    private Investigador investigador;

    public ExperimentoQuimico(String nombre, int duracionMin, boolean exito,
                              String tipoReactivo, Investigador investigador) {
        super(nombre, duracionMin, exito);
        this.tipoReactivo = tipoReactivo;
        this.investigador = investigador;
        investigador.incrementarExperimentos();
    }

    @Override
    public String mostrarInfo() {
        return "[Químico] " + nombre + " - Reactivo: " + tipoReactivo +
                " - Resultado: " + (exito ? "Éxito" : "Fallo") +
                " - Investigador: " + investigador.getNombre();
    }

    public Investigador getInvestigador() { return investigador; }
}
