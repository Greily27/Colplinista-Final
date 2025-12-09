package com.sena.colplinista.repository;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Materia;
import com.sena.colplinista.model.Nota;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface INotaRepository extends JpaRepository<Nota, Integer> {

    // Busca todas las notas de un estudiante
    List<Nota> findByEstudiante(Estudiante estudiante);
    
    // Busca todas las notas de una materia
    List<Nota> findByMateria(Materia materia);
    
    // Busca todas las notas en un periodo específico
    List<Nota> findByPeriodo(String periodo);
    
    // Busca las notas de un estudiante en una materia específica
    List<Nota> findByEstudianteAndMateria(Estudiante estudiante, Materia materia);
    
}