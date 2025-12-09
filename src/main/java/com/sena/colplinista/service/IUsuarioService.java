package com.sena.colplinista.service;

import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.Materia;
import com.sena.colplinista.model.Usuario;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface IUsuarioService {

	// ====== CRUD BÁSICO ======
	List<Usuario> findAll();

	Optional<Usuario> findById(Integer id);

	Usuario save(Usuario usuario);

	void deleteById(Integer id);

	// ====== BÚSQUEDAS PERSONALIZADAS ======
	Optional<Usuario> findByDocumento(String documento);

	Optional<Usuario> findByEmail(String email);

	List<Usuario> findByRolTipoRol(String tipoRol);

	List<Usuario> findByRolId(Integer idRol);

	// ====== GESTIÓN DE DOCENTES ======
	List<Usuario> findDocentesYDirectores();

	// ====== AUTENTICACIÓN ======
	Optional<Usuario> autenticar(String documento, String password);

	// ====== GESTIÓN DE ARCHIVOS ======
	String guardarImagen(MultipartFile file, String existingFileName);

	// ====== MÉTODOS ESPECÍFICOS PARA EL CONTROLADOR ======
	default void cambiarEstadoUsuario(Integer idUsuario, String nuevoEstado) {
		Usuario usuario = findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

		usuario.setEstado(Usuario.EstadoUsuario.valueOf(nuevoEstado));
		save(usuario);
	}

	Long contarDocentes();

	void guardarDocente(Usuario docente, MultipartFile file);

	void actualizarDocente(Usuario docente, MultipartFile file);

	void registrarUsuario(Usuario usuario);

	String guardarImagen(String foto);

	Usuario guardarUsuario(Usuario existente) throws IOException;

	Usuario buscarPorId(Integer id);

	Optional<Usuario> findByIdWithMateriasAndCursos(Integer id);

	Usuario asignarCursosYMaterias(Integer idUsuario, Set<Curso> cursos, Set<Materia> materias);

	Iterable<Path> findAllById(List<Integer> materias);

	void actualizarAsignacionesDocente(Usuario existente, List<Integer> cursosId, List<Integer> materiasId);

	List<Usuario> findByDocumentoContaining(String documento);

	Optional<Usuario> buscarPorDocumento(String documento);

	long countDocentesYDirectores();

	List<Usuario> findByNombresContainingIgnoreCase(String trim);

}