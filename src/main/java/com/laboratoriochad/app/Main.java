package com.laboratoriochad.app;

import com.laboratoriochad.modelo.*;
import com.laboratoriochad.servicios.ExperimentoServiceImpl;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExperimentoServiceImpl servicio = new ExperimentoServiceImpl();
        int opcion;

        do {
            System.out.println("\n--- GESTOR DE EXPERIMENTOS CHAD ---");
            System.out.println("1. Registrar investigador");
            System.out.println("2. Registrar experimento químico");
            System.out.println("3. Registrar experimento físico");
            System.out.println("4. Mostrar experimentos");
            System.out.println("5. Mostrar estadísticas");
            System.out.println("6. Generar reporte");
            System.out.println("7. Exportar investigadores a CSV");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    servicio.registrarInvestigador(new Investigador(nombre, edad));
                    System.out.println("Investigador registrado.");
                    break;

                case 2:
                    System.out.print("Nombre del experimento: ");
                    String nomExp = sc.nextLine();
                    System.out.print("Duración (min): ");
                    int dur = sc.nextInt();
                    sc.nextLine();
                    System.out.print("¿Fue exitoso? (true/false): ");
                    boolean exito = sc.nextBoolean();
                    sc.nextLine();
                    System.out.print("Tipo de reactivo: ");
                    String reactivo = sc.nextLine();

                    if (servicio.getInvestigadores().isEmpty()) {
                        System.out.println("⚠️ No hay investigadores registrados.");
                        break;
                    }
                    System.out.println("Seleccione investigador (índice): ");
                    for (int i = 0; i < servicio.getInvestigadores().size(); i++) {
                        System.out.println(i + " - " + servicio.getInvestigadores().get(i).getNombre());
                    }
                    int idx = sc.nextInt();
                    Investigador inv = servicio.getInvestigadores().get(idx);

                    ExperimentoQuimico eq = new ExperimentoQuimico(nomExp, dur, exito, reactivo, inv);
                    servicio.registrarExperimento(eq);
                    System.out.println("Experimento químico registrado.");
                    break;

                case 3:
                    System.out.print("Nombre del experimento: ");
                    String nomF = sc.nextLine();
                    System.out.print("Duración (min): ");
                    int durF = sc.nextInt();
                    sc.nextLine();
                    System.out.print("¿Fue exitoso? (true/false): ");
                    boolean exitoF = sc.nextBoolean();
                    sc.nextLine();
                    System.out.print("Instrumento utilizado: ");
                    String instrumento = sc.nextLine();

                    if (servicio.getInvestigadores().isEmpty()) {
                        System.out.println("⚠️ No hay investigadores registrados.");
                        break;
                    }

                    List<Investigador> lista = new ArrayList<>();
                    System.out.println("Ingrese índices de investigadores (finalice con -1):");
                    for (int i = 0; i < servicio.getInvestigadores().size(); i++) {
                        System.out.println(i + " - " + servicio.getInvestigadores().get(i).getNombre());
                    }
                    int id;
                    while ((id = sc.nextInt()) != -1) {
                        lista.add(servicio.getInvestigadores().get(id));
                    }

                    ExperimentoFisico ef = new ExperimentoFisico(nomF, durF, exitoF, instrumento, lista);
                    servicio.registrarExperimento(ef);
                    System.out.println("Experimento físico registrado.");
                    break;

                case 4:
                    servicio.listarExperimentos();
                    break;

                case 5:
                    servicio.mostrarEstadisticas();
                    break;

                case 6:
                    servicio.generarReporte();
                    break;

                case 7:
                    servicio.exportarCSV("investigadores.csv");
                    break;

                case 0:
                    System.out.println("👋 Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
