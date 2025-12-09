package com.sena.colplinista.repository;

import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IEstudianteRepository extends JpaRepository<Estudiante, Integer> {

	// ====== MÉTODOS EXISTENTES ======

	// Busca un estudiante por su documento (único)
	Estudiante findByDocumento(String documento);

	// Busca estudiantes por sus nombres (mejorado para búsqueda parcial)
	List<Estudiante> findByNombresContainingIgnoreCase(String nombres);

	// Busca estudiantes por el curso al que pertenecen
	List<Estudiante> findByCurso(Curso curso);

	// Busca estudiante por el ID del usuario relacionado
	Optional<Estudiante> findByUsuarioIdUsuario(Integer idUsuario);

	// ====== MÉTODOS NUEVOS NECESARIOS ======

	// Buscar estudiantes por estado
	List<Estudiante> findByEstado(Estudiante.EstadoEstudiante estado);

	// Contar estudiantes por curso (por ID del curso)
	Long countByCursoIdCurso(Integer idCurso);

	// Buscar estudiantes por nombre o documento (búsqueda combinada)
	List<Estudiante> findByNombresContainingIgnoreCaseOrDocumentoContainingIgnoreCase(String nombres, String documento);

	// Verificar si existe un estudiante con el documento
	boolean existsByDocumento(String documento);

	// Buscar estudiantes por ID del curso
	List<Estudiante> findByCursoIdCurso(Integer idCurso);

	// 🔹 SOLO MANTENEMOS MÉTODOS DE PROMEDIO (eliminamos edad)
	List<Estudiante> findByPromedioGreaterThanEqual(Double promedio);

	// ====== MÉTODOS DE CONSULTA PERSONALIZADOS ======

	// Buscar estudiantes activos por curso
	@Query("SELECT e FROM Estudiante e WHERE e.curso.idCurso = :idCurso AND e.estado = 'ACTIVO'")
	List<Estudiante> findEstudiantesActivosPorCurso(@Param("idCurso") Integer idCurso);

	// Buscar estudiantes con promedio mayor o igual a un valor
	@Query("SELECT e FROM Estudiante e WHERE e.promedio >= :promedioMin")
	List<Estudiante> findByPromedioGreaterThanEqualQuery(@Param("promedioMin") Double promedioMin);

	// Contar estudiantes por estado y curso
	@Query("SELECT COUNT(e) FROM Estudiante e WHERE e.estado = :estado AND e.curso.idCurso = :idCurso")
	Long countByEstadoAndCurso(@Param("estado") Estudiante.EstadoEstudiante estado, @Param("idCurso") Integer idCurso);

	// Buscar estudiantes por apellidos (búsqueda parcial)
	List<Estudiante> findByApellidosContainingIgnoreCase(String apellidos);

	// Obtener promedio general de todos los estudiantes
	@Query("SELECT AVG(e.promedio) FROM Estudiante e WHERE e.estado = 'ACTIVO'")
	Double findPromedioGeneralActivos();

	// Buscar estudiantes con mejor promedio
	@Query("SELECT e FROM Estudiante e WHERE e.promedio = (SELECT MAX(e2.promedio) FROM Estudiante e2 WHERE e2.estado = 'ACTIVO')")
	List<Estudiante> findEstudiantesConMejorPromedio();

	@Query("SELECT e FROM Estudiante e WHERE e.usuario.idUsuario = :idUsuario")
	Estudiante findByUsuarioId(@Param("idUsuario") Integer idUsuario);

	List<Estudiante> findByCurso_IdCurso(Integer idCurso);

	Optional<Estudiante> findByUsuario(Usuario usuario);

	Optional<Estudiante> findTopByUsuarioOrderByIdEstudianteDesc(Usuario usuario);

}
