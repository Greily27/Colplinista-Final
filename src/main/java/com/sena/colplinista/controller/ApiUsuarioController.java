package com.sena.colplinista.controller;

import com.sena.colplinista.dto.CursoDTO;
import com.sena.colplinista.dto.MateriaDTO;
import com.sena.colplinista.dto.UsuarioDTO;
import com.sena.colplinista.model.Usuario;
import com.sena.colplinista.service.ICursoService;
import com.sena.colplinista.service.IMateriaService;
import com.sena.colplinista.service.IUsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class ApiUsuarioController {

	@Autowired
	private IUsuarioService usuarioService;

	@Autowired
	private ICursoService cursoService;

	@Autowired
	private IMateriaService materiaService;

	// ✅ 1. Listar todos los usuarios (DTOs simples)
	@GetMapping("/usuarios")
	public ResponseEntity<List<UsuarioDTO>> listarUsuarios() {
		List<UsuarioDTO> usuarios = usuarioService.findAll().stream().map(UsuarioDTO::new).collect(Collectors.toList());
		return ResponseEntity.ok(usuarios);
	}

	// ✅ 2. Obtener usuario por ID
	@GetMapping("/usuario/{id}")
	public ResponseEntity<?> obtenerUsuario(@PathVariable Integer id) {
		Optional<Usuario> usuarioOpt = usuarioService.findById(id);
		if (usuarioOpt.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(new UsuarioDTO(usuarioOpt.get()));
	}

	// ✅ 3. Listar cursos (sin problemas de lazy)
	@GetMapping("/cursos")
	public ResponseEntity<List<CursoDTO>> listarCursos() {
		List<CursoDTO> cursos = cursoService.findAll().stream().map(CursoDTO::new).collect(Collectors.toList());
		return ResponseEntity.ok(cursos);
	}

	// ✅ 4. Listar materias (sin problemas de lazy)
	@GetMapping("/materias")
	public ResponseEntity<List<MateriaDTO>> listarMaterias() {
		List<MateriaDTO> materias = materiaService.findAll().stream().map(MateriaDTO::new).collect(Collectors.toList());
		return ResponseEntity.ok(materias);
	}

	// ✅ 5. Crear un nuevo usuario
	@PostMapping("/usuario")
	public ResponseEntity<UsuarioDTO> crearUsuario(@RequestBody Usuario usuario) {
		Usuario nuevo = usuarioService.save(usuario);
		return ResponseEntity.ok(new UsuarioDTO(nuevo));
	}

	// ✅ 6. Actualizar usuario
	@PutMapping("/usuario/{id}")
	public ResponseEntity<?> actualizarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
		Optional<Usuario> existenteOpt = usuarioService.findById(id);
		if (existenteOpt.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		Usuario existente = existenteOpt.get();
		existente.setNombres(usuario.getNombres());
		existente.setApellidos(usuario.getApellidos());
		existente.setEmail(usuario.getEmail());
		existente.setRol(usuario.getRol());

		Usuario actualizado = usuarioService.save(existente);
		return ResponseEntity.ok(new UsuarioDTO(actualizado));
	}

	// ✅ 7. Eliminar usuario
	@DeleteMapping("/usuario/{id}")
	public ResponseEntity<?> eliminarUsuario(@PathVariable Integer id) {
		Optional<Usuario> usuarioOpt = usuarioService.findById(id);
		if (usuarioOpt.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		usuarioService.deleteById(id);
		return ResponseEntity.ok().build();
	}
}
