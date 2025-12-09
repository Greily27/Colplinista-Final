package com.sena.colplinista.repository;

import com.sena.colplinista.model.Asistencia;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Materia;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAsistenciaRepository extends JpaRepository<Asistencia, Integer> {

	// Busca asistencias por un estudiante específico
	List<Asistencia> findByEstudiante(Estudiante estudiante);

	// Busca asistencias por una materia en particular
	List<Asistencia> findByMateria(Materia materia);

	// Busca asistencias por una fecha específica
	List<Asistencia> findByFecha(Date fecha);

	// Busca asistencias de un estudiante en una fecha específica
	List<Asistencia> findByEstudianteAndFecha(Estudiante estudiante, Date fecha);

	Asistencia findByMateriaIdMateriaAndEstudianteIdEstudianteAndFecha(Integer idMateria, Integer idEstudiante,
			Date fecha);

}