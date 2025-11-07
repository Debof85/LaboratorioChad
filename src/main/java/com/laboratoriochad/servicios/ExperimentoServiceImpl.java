package com.laboratoriochad.servicios;

import com.laboratoriochad.interfaces.IExperimentoService;
import com.laboratoriochad.modelo.Experimento;
import com.laboratoriochad.modelo.Investigador;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class ExperimentoServiceImpl implements IExperimentoService {
    private List<Experimento> experimentos = new ArrayList<>();
    private List<Investigador> investigadores = new ArrayList<>();

    public void registrarInvestigador(Investigador i) {
        investigadores.add(i);
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }

    @Override
    public void registrarExperimento(Experimento e) {
        experimentos.add(e);
    }

    @Override
    public void listarExperimentos() {
        if (experimentos.isEmpty()) {
            System.out.println("No hay experimentos registrados.");
            return;
        }
        for (Experimento e : experimentos) {
            System.out.println(e.mostrarInfo());
        }
    }

    @Override
    public void mostrarEstadisticas() {
        if (experimentos.isEmpty()) {
            System.out.println("No hay experimentos para analizar.");
            return;
        }

        long exitosos = experimentos.stream().filter(Experimento::isExito).count();
        long fallidos = experimentos.size() - exitosos;

        Experimento mayorDuracion = experimentos.stream()
                .max(Comparator.comparingInt(Experimento::getDuracionMin)).orElse(null);

        double promedioDuracion = experimentos.stream()
                .mapToInt(Experimento::getDuracionMin).average().orElse(0);

        double porcentajeExito = (double) exitosos / experimentos.size() * 100;

        Investigador top = investigadores.stream()
                .max(Comparator.comparingInt(Investigador::getCantidadExperimentos))
                .orElse(null);

        System.out.println("\n📊 Estadísticas:");
        System.out.println("Éxitos: " + exitosos);
        System.out.println("Fallos: " + fallidos);
        System.out.println("Promedio de duración: " + promedioDuracion + " min");
        System.out.println("Porcentaje de éxito: " + porcentajeExito + "%");
        if (mayorDuracion != null)
            System.out.println("Experimento más largo: " + mayorDuracion.getNombre() +
                    " (" + mayorDuracion.getDuracionMin() + " min)");
        if (top != null)
            System.out.println("Investigador con más experimentos: " + top.getNombre());
    }

    @Override
    public void generarReporte() {
        System.out.println("\n--- Reporte General ---");
        mostrarEstadisticas();
        listarExperimentos();
    }

    @Override
    public void exportarCSV(String rutaArchivo) {
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            writer.write("nombre,edad,cantidad_experimentos\n");
            for (Investigador i : investigadores) {
                writer.write(i.getNombre() + "," + i.getEdad() + "," + i.getCantidadExperimentos() + "\n");
            }
            System.out.println("✅ Archivo CSV exportado en: " + rutaArchivo);
        } catch (IOException e) {
            System.out.println("Error al exportar CSV: " + e.getMessage());
        }
    }

    @Override
    public List<Experimento> getExperimentos() {
        return experimentos;
    }
}
