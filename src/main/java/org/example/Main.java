package org.example;

import jakarta.persistence.*;
import org.example.Entity.Curso;
import org.example.Entity.Estudiante;
import org.example.Entity.Inscripcion;
import org.example.Entity.Profesor;
import org.example.services.ReporteService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("AcademiaPU");
        EntityManager em = emf.createEntityManager();
        ReporteService reporteService = new ReporteService(em);

        Scanner scanner = new Scanner(System.in);

        try {
            int opcion;
            do {
                System.out.println("\n===== MENÚ DE REPORTES =====");
                System.out.println("1. Cursos con total de inscripciones y promedio de créditos");
                System.out.println("2. Cursos con al menos 2 inscripciones");
                System.out.println("3. Estudiantes con más de 2 cursos");
                System.out.println("4. Buscar inscripciones avanzadas");
                System.out.println("5. Carga académica de profesores");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1 -> {
                        List<Object[]> resultados = reporteService.obtenerResumenCursos();
                        resultados.forEach(r ->
                                System.out.printf("Curso: %-25s | Total inscripciones: %-3d | Promedio créditos: %.2f\n",
                                        r[0], r[1], r[2]));
                    }
                    case 2 -> {
                        List<Object[]> resultados = reporteService.cursosConMinimoDosInscripciones();
                        resultados.forEach(r ->
                                System.out.printf("Curso: %-25s | Inscripciones: %d\n", r[0], r[1]));
                    }
                    case 3 -> {
                        List<Object[]> resultados = reporteService.obtenerEstudiantesConMasDeDosCursos();
                        resultados.forEach(r ->
                                System.out.printf("Estudiante: %-20s | Email: %-25s | Cantidad Cursos: %d\n",
                                        r[0], r[1], r[2]));
                    }
                    case 4 -> {
                        // Ingreso de filtros opcionales
                        System.out.print("Fecha inicio (yyyy-mm-dd o Enter): ");
                        String inicioStr = scanner.nextLine();
                        LocalDate inicio = inicioStr.isEmpty() ? null : LocalDate.parse(inicioStr);

                        System.out.print("Fecha fin (yyyy-mm-dd o Enter): ");
                        String finStr = scanner.nextLine();
                        LocalDate fin = finStr.isEmpty() ? null : LocalDate.parse(finStr);

                        System.out.print("Estado (PLANIFICACION, EN_PROGRESO, COMPLETADO, CANCELADO o Enter): ");
                        String estadoStr = scanner.nextLine();
                        Inscripcion.estadoInscripcion estado = estadoStr.isEmpty() ? null :
                                Inscripcion.estadoInscripcion.valueOf(estadoStr.toUpperCase());

                        System.out.print("Nombre estudiante (opcional): ");
                        String nombreEst = scanner.nextLine();

                        System.out.print("Código de curso (opcional): ");
                        String codigoCurso = scanner.nextLine();

                        List<Inscripcion> resultados = reporteService.buscarInscripcionesAvanzado(
                                inicio, fin, estado, nombreEst, codigoCurso);

                        if (resultados.isEmpty()) {
                            System.out.println("No se encontraron resultados.");
                        } else {
                            for (Inscripcion i : resultados) {
                                System.out.printf("Estudiante: %-15s | Curso: %-20s | Fecha: %s | Estado: %s\n",
                                        i.getEstudiante().getNombre(),
                                        i.getCurso().getNombre(),
                                        i.getFechaInscripcion(),
                                        i.getEstado());
                            }
                        }
                    }
                    case 5 -> {
                        List<Object[]> resultados = reporteService.obtenerCargaAcademicaPorProfesor();
                        resultados.forEach(r ->
                                System.out.printf("Profesor: %-20s | Créditos totales: %d\n", r[0], r[1]));
                    }
                    case 0 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opción inválida");
                }

            } while (opcion != 0);
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }
}