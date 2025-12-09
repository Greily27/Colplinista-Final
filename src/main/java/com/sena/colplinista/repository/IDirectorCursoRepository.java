package com.sena.colplinista.repository;

import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.DirectorCurso;
import com.sena.colplinista.model.Materia;
import java.time.Year;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDirectorCursoRepository extends JpaRepository<DirectorCurso, Integer> {

    // Devuelve un único director de curso por id de usuario
    DirectorCurso findByUsuario_IdUsuario(Integer idUsuario);

    // Buscar los directores asignados a un curso
    Optional<DirectorCurso> findByCurso(Curso curso);

    // Buscar directores por materia
    List<DirectorCurso> findByMateria(Materia materia);

    // Buscar director de curso por curso y año
    Optional<DirectorCurso> findByCursoAndYear(Curso curso, Year year);
}
