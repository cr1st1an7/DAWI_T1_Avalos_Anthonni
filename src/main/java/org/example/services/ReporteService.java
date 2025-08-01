package org.example.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.Entity.Inscripcion;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class ReporteService {
    private EntityManager em;

    public ReporteService(EntityManager em){
        this.em = em;
    }
    public List<Object[]> obtenerResumenCursos() {
        String jpql = """
        SELECT c.nombre, COUNT(i), AVG(c.creditos)
        FROM Curso c
        JOIN c.inscripciones i
        GROUP BY c.id, c.nombre""";

        return em.createQuery(jpql, Object[].class).getResultList();
    }

    public List<Object[]> cursosConMinimoDosInscripciones() {
        String jpql = """
        SELECT c.nombre, COUNT(i)
        FROM Curso c
        JOIN c.inscripciones i
        GROUP BY c.id, c.nombre
        HAVING COUNT(i) >= 2""";

        return em.createQuery(jpql, Object[].class).getResultList();
    }

    public List<Object[]> obtenerEstudiantesConMasDeDosCursos() {
        String jpql = """
        SELECT e.nombre, e.email, COUNT(i)
        FROM Estudiante e
        JOIN e.inscripciones i
        GROUP BY e.id, e.nombre, e.email
        HAVING COUNT(i) > 2""";

        return em.createQuery(jpql, Object[].class).getResultList();
    }

    public List<Inscripcion> buscarInscripcionesAvanzado(
            LocalDate fechaInicio,
            LocalDate fechaFin,
            Inscripcion.estadoInscripcion estado,
            String nombreEstudiante,
            String codigoCurso
    ) {
        StringBuilder jpql = new StringBuilder("SELECT i FROM Inscripcion i WHERE 1=1");

        if (fechaInicio != null) {
            jpql.append(" AND i.fechaInscripcion >= :inicio");
        }
        if (fechaFin != null) {
            jpql.append(" AND i.fechaInscripcion <= :fin");
        }
        if (estado != null) {
            jpql.append(" AND i.estado = :estado");
        }
        if (nombreEstudiante != null && !nombreEstudiante.isEmpty()) {
            jpql.append(" AND LOWER(i.estudiante.nombre) LIKE LOWER(:nombreEst)");
        }
        if (codigoCurso != null && !codigoCurso.isEmpty()) {
            jpql.append(" AND i.curso.codigo = :codigoCurso");
        }

        jpql.append(" ORDER BY i.fechaInscripcion DESC");

        TypedQuery<Inscripcion> query = em.createQuery(jpql.toString(), Inscripcion.class);

        if (fechaInicio != null) query.setParameter("inicio", fechaInicio);
        if (fechaFin != null) query.setParameter("fin", fechaFin);
        if (estado != null) query.setParameter("estado", estado);
        if (nombreEstudiante != null && !nombreEstudiante.isEmpty())
            query.setParameter("nombreEst", "%" + nombreEstudiante + "%");
        if (codigoCurso != null && !codigoCurso.isEmpty())
            query.setParameter("codigoCurso", codigoCurso);

        return query.getResultList();
    }

    public List<Object[]> obtenerCargaAcademicaPorProfesor() {
        try {
            return em.createQuery("""
            SELECT p.nombre, SUM(c.creditos)
            FROM Profesor p
            JOIN p.cursos cp
            JOIN cp.curso c
            GROUP BY p.id, p.nombre
            HAVING COUNT(cp) > 0
        """, Object[].class).getResultList();
        } catch (Exception e) {
            System.out.println("Error en la consulta de carga académica: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}