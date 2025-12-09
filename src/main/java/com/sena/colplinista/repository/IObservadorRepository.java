package com.sena.colplinista.repository;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Observador;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IObservadorRepository extends JpaRepository<Observador, Integer> {

	// Busca todas las observaciones de un estudiante
	List<Observador> findByEstudiante(Estudiante estudiante);

	// Busca todas las observaciones realizadas por un usuario
	List<Observador> findByUsuarioIdUsuario(Integer idUsuario);
}