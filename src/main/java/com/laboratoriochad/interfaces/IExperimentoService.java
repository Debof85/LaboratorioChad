package com.laboratoriochad.interfaces;

import com.laboratoriochad.modelo.Experimento;
import java.util.List;

public interface IExperimentoService {
    void registrarExperimento(Experimento e);
    void listarExperimentos();
    void mostrarEstadisticas();
    void generarReporte();
    void exportarCSV(String rutaArchivo);
    List<Experimento> getExperimentos();
}

