package com.sena.colplinista.repository;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Matricula;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMatriculaRepository extends JpaRepository<Matricula, Integer> {

	// Buscar matrícula por estudiante
	Optional<Matricula> findByEstudiante(Estudiante estudiante);

	// Buscar matrículas por año académico
	List<Matricula> findByYearAcademic(Integer yearAcademic);

	// Buscar por referencia de pago (Stripe)
	Optional<Matricula> findByReferenciaPago(String referenciaPago);

	/**
	 * Buscar la matrícula MÁS RECIENTE de un estudiante por número de documento.
	 * 
	 * Importante: - NO se usa estado, porque Matricula NO tiene ese campo. - Se
	 * ordena por fecha de matrícula descendente.
	 */
	Optional<Matricula> findTopByEstudiante_DocumentoOrderByFechaMatriculaDesc(String documento);
}
