package com.sena.colplinista.repository;

import com.sena.colplinista.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ICursoRepository extends JpaRepository<Curso, Integer> {

    // Buscar por nombre del curso
    Curso findByNombreDelCurso(String nombreDelCurso);

    // Contador de estudiantes por curso
    @Query("SELECT COUNT(e) FROM Estudiante e WHERE e.curso.idCurso = :idCurso")
    Long contarEstudiantesPorCurso(Integer idCurso);

}
