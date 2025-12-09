package com.sena.colplinista.repository;

import com.sena.colplinista.model.Usuario;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {

	/** ===================== BÚSQUEDAS BÁSICAS ===================== */
	Optional<Usuario> findByDocumento(String documento);

	Optional<Usuario> findByEmail(String email);

	List<Usuario> findByRol_IdRol(Integer idRol);

	List<Usuario> findByRol_TipoRol(String tipoRol);

	List<Usuario> findByDocumentoContainingIgnoreCase(String documento);

	List<Usuario> findByRol_TipoRolIn(List<String> tiposRol);

	List<Usuario> findByRol_TipoRolAndEstado(String tipoRol, Usuario.EstadoUsuario estado);

	List<Usuario> findByEstadoIn(List<Usuario.EstadoUsuario> estados);

	List<Usuario> findByDocumentoContaining(String documento);

	/** ===================== CONSULTAS PERSONALIZADAS ===================== */
	/**
	 * ===================== USUARIO COMPLETO (ROL + CURSOS + MATERIAS)
	 * =====================
	 */
	@EntityGraph(attributePaths = { "rol", "cursos", "materias" })
	@Query("SELECT u FROM Usuario u WHERE u.idUsuario = :id")
	Optional<Usuario> findUsuarioCompleto(@Param("id") Integer id);

	@Query("SELECT u FROM Usuario u WHERE " + "LOWER(u.nombres) LIKE LOWER(CONCAT('%', :termino, '%')) OR "
			+ "LOWER(u.apellidos) LIKE LOWER(CONCAT('%', :termino, '%')) OR "
			+ "u.documento LIKE CONCAT('%', :termino, '%')")
	List<Usuario> buscarPorNombreApellidoODocumento(@Param("termino") String termino);

	@Query("SELECT u FROM Usuario u WHERE "
			+ "LOWER(CONCAT(u.nombres, ' ', u.apellidos)) LIKE LOWER(CONCAT('%', :termino, '%')) OR "
			+ "u.documento LIKE CONCAT('%', :termino, '%')")
	List<Usuario> buscarPorNombreCompletoODocumento(@Param("termino") String termino);

	@Query("SELECT u FROM Usuario u WHERE u.documento LIKE %:documento% AND u.rol.idRol IN :roles")
	List<Usuario> findByDocumentoContainingAndRolIn(@Param("documento") String documento,
			@Param("roles") List<Integer> roles);

	/** ===================== CONTADORES ===================== */
	long countByRol_TipoRol(String tipoRol);

	@Query("SELECT COUNT(u) FROM Usuario u WHERE u.rol.idRol IN (2, 3)")
	Long contarDocentes();

	/** ===================== DOCENTES Y DIRECTORES ===================== */
	@Query("SELECT u FROM Usuario u WHERE u.rol.idRol IN (2, 3)")
	List<Usuario> findDocentes();

	// Obtiene lista de docentes y directores
	@Query("SELECT u FROM Usuario u WHERE u.rol.id IN (2, 3)")
	List<Usuario> findDocentesYDirectores();

	// Cuenta los docentes y directores
	@Query("SELECT COUNT(u) FROM Usuario u WHERE u.rol.id IN (2, 3)")
	long countDocentesYDirectores();

	/** ===================== RELACIONES COMPLETAS ===================== */

	@EntityGraph(attributePaths = { "materias", "cursos" })
	@Query("SELECT u FROM Usuario u WHERE u.idUsuario = :id")
	Optional<Usuario> findByIdWithMateriasAndCursos(@Param("id") Integer id);

	@EntityGraph(attributePaths = { "materias", "cursos" })
	@Query("SELECT u FROM Usuario u WHERE u.rol.tipoRol IN ('DOCENTE', 'DIRECTOR_CURSO')")
	List<Usuario> findDocentesYDirectoresConMaterias();

	Optional<Usuario> findByDocumentoAndPassword(String documento, String password);

	@Query("SELECT u FROM Usuario u LEFT JOIN FETCH u.materias WHERE u.documento = :documento")
	Optional<Usuario> cargarUsuarioConMaterias(@Param("documento") String documento);

}