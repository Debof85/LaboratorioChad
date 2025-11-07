package com.laboratoriochad.modelo;

import java.util.List;

public class ExperimentoFisico extends Experimento {
    private String instrumento;
    private List<Investigador> investigadores;

    public ExperimentoFisico(String nombre, int duracionMin, boolean exito,
                             String instrumento, List<Investigador> investigadores) {
        super(nombre, duracionMin, exito);
        this.instrumento = instrumento;
        this.investigadores = investigadores;
        for (Investigador i : investigadores) {
            i.incrementarExperimentos();
        }
    }

    @Override
    public String mostrarInfo() {
        StringBuilder nombres = new StringBuilder();
        for (Investigador i : investigadores) {
            nombres.append(i.getNombre()).append(", ");
        }
        return "[Físico] " + nombre + " - Instrumento: " + instrumento +
                " - Resultado: " + (exito ? "Éxito" : "Fallo") +
                " - Investigadores: " + nombres;
    }

    public List<Investigador> getInvestigadores() { return investigadores; }
}
