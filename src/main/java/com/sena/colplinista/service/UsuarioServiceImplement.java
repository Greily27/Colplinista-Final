package com.sena.colplinista.service;

import com.sena.colplinista.model.*;
import com.sena.colplinista.repository.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

@Service
public class UsuarioServiceImplement implements IUsuarioService {

	@Autowired
	private IUsuarioRepository usuarioRepository;

	@Autowired
	private IRolRepository rolRepository;

	@Autowired
	private IMateriaRepository materiaRepository;

	@Autowired
	private ICursoRepository cursoRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	// ====================== CRUD ======================
	@Override
	public List<Usuario> findAll() {
		return usuarioRepository.findAll();
	}

	@Override
	public Optional<Usuario> findById(Integer id) {
		return usuarioRepository.findById(id);
	}

	@Override
	public Usuario save(Usuario usuario) {

		boolean esNuevo = (usuario.getIdUsuario() == null);

		// Validaciones SOLO para creación
		if (esNuevo) {
			usuarioRepository.findByEmail(usuario.getEmail()).ifPresent(u -> {
				throw new RuntimeException("Ya existe un usuario con ese email");
			});

			usuarioRepository.findByDocumento(usuario.getDocumento()).ifPresent(u -> {
				throw new RuntimeException("Ya existe un usuario con ese documento");
			});
		}

		// Encriptar password si no está encriptado
		if (usuario.getPassword() != null && !usuario.getPassword().startsWith("$2a$")) {
			usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
		}

		// Foto por defecto
		if (usuario.getFoto() == null || usuario.getFoto().isEmpty()) {
			usuario.setFoto("default.jpg");
		}

		// Rol por defecto
		if (usuario.getRol() == null) {
			Rol rolRegistrado = rolRepository.findByTipoRol("USER");
			usuario.setRol(rolRegistrado);
		}

		// Estado por defecto
		if (usuario.getEstado() == null) {
			usuario.setEstado(Usuario.EstadoUsuario.ACTIVO);
		}

		return usuarioRepository.save(usuario);
	}

	@Override
	public void deleteById(Integer id) {
		usuarioRepository.deleteById(id);
	}

	// ================= DOCENTES / DIRECTORES ==================

	@Override
	@Transactional
	public void actualizarAsignacionesDocente(Usuario existente, List<Integer> cursosId, List<Integer> materiasId) {

		if (existente == null) {
			throw new RuntimeException("Usuario no encontrado");
		}

		// CURSOS
		if (cursosId != null) {
			if (!cursosId.isEmpty()) {
				List<Curso> cursos = cursoRepository.findAllById(cursosId);
				existente.setCursos(new HashSet<>(cursos));
			} else {
				existente.getCursos().clear();
			}
		}

		// MATERIAS
		if (materiasId != null) {
			if (!materiasId.isEmpty()) {
				List<Materia> materias = materiaRepository.findAllById(materiasId);
				existente.setMaterias(new HashSet<>(materias));
			} else {
				existente.getMaterias().clear();
			}
		}
	}

	@Override
	@Transactional
	public List<Usuario> findDocentesYDirectores() {
		List<Usuario> usuarios = usuarioRepository.findDocentesYDirectores();
		usuarios.forEach(u -> {
			if (u.getMaterias() != null)
				u.getMaterias().size();
			if (u.getCursos() != null)
				u.getCursos().size();
		});
		return usuarios;
	}

	@Override
	public Long contarDocentes() {
		return usuarioRepository.contarDocentes();
	}

	// ================== AUTENTICACIÓN ==================

	@Override
	public Optional<Usuario> autenticar(String documento, String password) {
		Optional<Usuario> usuarioOpt = usuarioRepository.findByDocumento(documento);
		if (usuarioOpt.isPresent()) {
			Usuario usuario = usuarioOpt.get();
			if (passwordEncoder.matches(password, usuario.getPassword())) {
				return Optional.of(usuario);
			}
		}
		return Optional.empty();
	}

	// ================== GESTIÓN IMÁGENES ==================

	@Override
	public String guardarImagen(MultipartFile file, String existingFileName) {

		if (file == null || file.isEmpty()) {
			return (existingFileName != null) ? existingFileName : "default.jpg";
		}

		try {
			Path imageDir = Path.of("images");
			if (!Files.exists(imageDir)) {
				Files.createDirectories(imageDir);
			}

			String nombreArchivo = System.currentTimeMillis() + "_" + file.getOriginalFilename();
			Path rutaArchivo = imageDir.resolve(nombreArchivo);

			if (existingFileName != null && !existingFileName.equals("default.jpg")) {
				Files.deleteIfExists(imageDir.resolve(existingFileName));
			}

			Files.copy(file.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);
			return nombreArchivo;

		} catch (IOException e) {
			throw new RuntimeException("Error al guardar la imagen: " + e.getMessage());
		}
	}

	@Override
	public String guardarImagen(String foto) {
		return (foto == null || foto.isEmpty()) ? "default.jpg" : foto;
	}

	@Override
	public void guardarDocente(Usuario docente, MultipartFile file) {

		// Guardar o mantener foto
		if (file != null && !file.isEmpty()) {
			docente.setFoto(guardarImagen(file, docente.getFoto()));
		}

		// Validación correcta
		usuarioRepository.findByDocumento(docente.getDocumento()).ifPresent(u -> {
			throw new RuntimeException("Ya existe un usuario con ese documento");
		});

		// Encriptar password
		if (docente.getPassword() != null && !docente.getPassword().startsWith("$2a$")) {
			docente.setPassword(passwordEncoder.encode(docente.getPassword()));
		}

		usuarioRepository.save(docente);
	}

	@Override
	public Optional<Usuario> buscarPorDocumento(String documento) {
		if (documento == null || documento.trim().isEmpty()) {
			return Optional.empty();
		}
		return usuarioRepository.findByDocumento(documento.trim());
	}

	@Override
	public void actualizarDocente(Usuario docente, MultipartFile file) {

		if (file != null && !file.isEmpty()) {
			docente.setFoto(guardarImagen(file, docente.getFoto()));
		}

		usuarioRepository.save(docente);
	}

	@Override
	public void registrarUsuario(Usuario usuario) {
		save(usuario);
	}

	@Override
	public Usuario guardarUsuario(Usuario usuario) {
		return save(usuario);
	}

	@Override
	public Usuario buscarPorId(Integer id) {
		return usuarioRepository.findById(id).orElse(null);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Usuario> findByIdWithMateriasAndCursos(Integer id) {
		return usuarioRepository.findByIdWithMateriasAndCursos(id);
	}

	@Override
	@Transactional
	public Usuario asignarCursosYMaterias(Integer idUsuario, Set<Curso> cursos, Set<Materia> materias) {
		Usuario usuario = usuarioRepository.findByIdWithMateriasAndCursos(idUsuario)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

		usuario.getCursos().clear();
		usuario.getCursos().addAll(cursos);

		usuario.getMaterias().clear();
		usuario.getMaterias().addAll(materias);

		return usuarioRepository.save(usuario);
	}

	@Override
	public long countDocentesYDirectores() {
		return usuarioRepository.countDocentesYDirectores();
	}

	@Override
	public Optional<Usuario> findByDocumento(String documento) {
		return usuarioRepository.findByDocumento(documento);
	}

	@Override
	public Optional<Usuario> findByEmail(String email) {
		return usuarioRepository.findByEmail(email);
	}

	@Override
	public List<Usuario> findByRolTipoRol(String tipoRol) {
		return usuarioRepository.findByRol_TipoRol(tipoRol);
	}

	@Override
	public List<Usuario> findByRolId(Integer idRol) {
		return usuarioRepository.findByRol_IdRol(idRol);
	}

	@Override
	public List<Usuario> findByDocumentoContaining(String documento) {
		return usuarioRepository.findByDocumentoContaining(documento);
	}

	@Override
	public Iterable<Path> findAllById(List<Integer> materias) {
	    return null; // No se usa, pendiente de eliminación
	}

	@Override
	public List<Usuario> findByNombresContainingIgnoreCase(String trim) {
		// TODO Auto-generated method stub
		return null;
	}
}