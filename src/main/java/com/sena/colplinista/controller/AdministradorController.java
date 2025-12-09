package com.sena.colplinista.controller;

import com.sena.colplinista.dto.*;
import com.sena.colplinista.model.*;
import com.sena.colplinista.service.*;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Controller
@RequestMapping("/admin")
public class AdministradorController {

	@Autowired
	private IUsuarioService usuarioService;
	@Autowired
	private ICursoService cursoService;
	@Autowired
	private IRolService rolService;
	@Autowired
	private IEstudianteService estudianteService;
	@Autowired
	private IMateriaService materiaService;
	@Autowired
	private IEventosService eventosService;
	
	// ===================== VALIDAR SESIÓN =====================
	private boolean validarSesionAdmin(HttpSession session) {
		Usuario u = (Usuario) session.getAttribute("usuarioLogueado");
		return u != null && u.getRol() != null && "ADMIN".equalsIgnoreCase(u.getRol().getTipoRol());
	}

	// ===================== DASHBOARD =====================
	@GetMapping({ "/home", "", "/" })
	public String home(Model model, HttpSession session) {

		if (!validarSesionAdmin(session)) {
			return "redirect:/usuario/sesion";
		}

		cargarDatosDashboard(model);
		Usuario usuarioLogueado = (Usuario) session.getAttribute("usuarioLogueado");
		model.addAttribute("usuario", usuarioLogueado);
		model.addAttribute("docenteForm", new Usuario());
		model.addAttribute("estudianteForm", new Estudiante());

		return "admin/admin";
	}

	private void cargarDatosDashboard(Model model) {

		List<Usuario> docentes = usuarioService.findDocentesYDirectores();
		List<Estudiante> estudiantes = estudianteService.findAll();

		model.addAttribute("listaDocentes", docentes);
		model.addAttribute("listaEstudiantes", estudiantes);
		model.addAttribute("totalDocentes", usuarioService.countDocentesYDirectores());
		model.addAttribute("totalEstudiantes", estudiantes.size());
		model.addAttribute("totalUsuarios", usuarioService.findAll().size());
		model.addAttribute("totalCursos", cursoService.count());
		model.addAttribute("cursosList", cursoService.findAll());
		model.addAttribute("materiasList", materiaService.findAll());
	}

	@PostMapping("/usuario/{id}/actualizar-perfil")
	public String actualizarPerfil(@PathVariable Integer id, @RequestParam String nombres,
			@RequestParam String apellidos, @RequestParam String email, @RequestParam String celular,
			@RequestParam String direccion, @RequestParam(required = false) MultipartFile file, HttpSession session,
			RedirectAttributes ra) {

		try {
			Usuario u = usuarioService.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

			u.setNombres(nombres);
			u.setApellidos(apellidos);
			u.setEmail(email);
			u.setCelular(celular);
			u.setDireccion(direccion);

			if (file != null && !file.isEmpty()) {
				u.setFoto(usuarioService.guardarImagen(file, u.getFoto()));
			}

			usuarioService.save(u);

			// 🔥 ACTUALIZAR LA SESIÓN CON LA NUEVA INFO
			session.setAttribute("usuarioLogueado", u);

			ra.addFlashAttribute("success", "Perfil actualizado correctamente");

		} catch (Exception e) {
			ra.addFlashAttribute("error", "Error al actualizar perfil: " + e.getMessage());
		}

		return "redirect:/admin/home";
	}

	// ===================== LISTADO DE CURSOS =====================
	@GetMapping("/cursos/listar")
	@ResponseBody
	public ResponseEntity<?> listarCursos() {
		try {
			List<CursoDTO> cursos = cursoService.findAll().stream()
					.map(curso -> new CursoDTO(curso, cursoService.contarEstudiantes(curso.getIdCurso()) // 👈 cantidad
					)).toList();

			return ResponseEntity.ok(cursos);

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Error al cargar cursos");
		}
	}

	@GetMapping("/materias/listar")
	@ResponseBody
	public ResponseEntity<?> listarMaterias() {
		try {
			List<MateriaDTO> materias = materiaService.findAll().stream().map(MateriaDTO::new).toList();
			return ResponseEntity.ok(materias);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Error al cargar materias");
		}
	}

	@GetMapping("/listas")
	@ResponseBody
	public ResponseEntity<?> cargarListas() {

		List<CursoDTO> cursos = cursoService.findAll().stream()
				.map(curso -> new CursoDTO(curso, cursoService.contarEstudiantes(curso.getIdCurso()) // cantidad
				)).toList();

		List<MateriaDTO> materias = materiaService.findAll().stream().map(MateriaDTO::new).toList();

		Map<String, Object> data = new HashMap<>();
		data.put("cursos", cursos);
		data.put("materias", materias);

		return ResponseEntity.ok(data);
	}

	// ===================== BUSCAR DOCENTE =====================
	@Transactional(readOnly = true)
	@GetMapping("/docentes/buscar")
	public ResponseEntity<?> buscarDocentes(@RequestParam(required = false) String documento,
			@RequestParam(required = false) String nombre) {

		try {

			List<Usuario> usuarios;

			// Buscar por documento
			if (documento != null && !documento.isBlank()) {
				usuarios = usuarioService.findByDocumentoContaining(documento.trim());
			}
			// Buscar por nombre (nombres o apellidos que contengan el texto)
			else if (nombre != null && !nombre.isBlank()) {
				usuarios = usuarioService.findByNombresContainingIgnoreCase(nombre.trim());
			}
			// Si no envía nada
			else {
				return ResponseEntity.badRequest().body("Debe enviar un parámetro de búsqueda.");
			}

			// Filtrar solo roles docente (2) o director (3)
			List<Map<String, Object>> result = usuarios.stream()
					.filter(u -> u.getRol() != null && (u.getRol().getIdRol() == 2 || u.getRol().getIdRol() == 3))
					.map(u -> Map.of("idUsuario", u.getIdUsuario(), "nombres", u.getNombres(), "email", u.getEmail(),
							"documento", u.getDocumento(), "foto", u.getFoto(), "estado", u.getEstado().name(),
							"materias", u.getMaterias().stream().map(Materia::getMateria).toList(), "cursos",
							u.getCursos().stream().map(Curso::getNombreDelCurso).toList()))
					.toList();

			return ResponseEntity.ok(result);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.internalServerError().body("Error al buscar docente");
		}
	}

	// ===================== CAMBIAR ESTADO =====================
	@PostMapping("/usuarios/cambiarEstadoPorTipo")
	@ResponseBody
	public ResponseEntity<String> cambiarEstado(@RequestBody Map<String, Object> data) {

		try {
			String nuevoEstado = data.get("estado").toString();
			String rol = data.get("rol").toString().toUpperCase();

			Integer idUsuario = data.get("idUsuario") != null ? Integer.valueOf(data.get("idUsuario").toString())
					: null;

			Integer idEstudiante = data.get("idEstudiante") != null
					? Integer.valueOf(data.get("idEstudiante").toString())
					: null;

			if (rol.equals("ESTUDIANTE") && idEstudiante != null) {

				Estudiante est = estudianteService.buscarPorId(idEstudiante);
				if (est == null)
					return ResponseEntity.badRequest().body("Estudiante no encontrado");

				est.setEstado(Estudiante.EstadoEstudiante.valueOf(nuevoEstado));
				estudianteService.save(est);

				return ResponseEntity.ok("Estado del estudiante actualizado");

			} else if ((rol.equals("DOCENTE") || rol.equals("DIRECTOR_CURSO")) && idUsuario != null) {

				Usuario u = usuarioService.findById(idUsuario)
						.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

				u.setEstado(Usuario.EstadoUsuario.valueOf(nuevoEstado));
				usuarioService.save(u);

				return ResponseEntity.ok("Estado actualizado");
			}

			return ResponseEntity.badRequest().body("Rol no reconocido");

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
		}
	}

	// ===================== OBTENER USUARIO POR ID =====================
	@GetMapping("/usuario/{id}")
	@ResponseBody
	@Transactional(readOnly = true)
	public ResponseEntity<?> getUsuarioById(@PathVariable Integer id) {

		try {
			Usuario u = usuarioService.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

			return ResponseEntity.ok(new UsuarioDTO(u));

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
		}
	}

	// ===================== ACTUALIZAR USUARIO =====================
	@PostMapping("/usuario/{id}/actualizar")
	public String actualizarUsuario(@PathVariable Integer id, @RequestParam Map<String, String> params,
			@RequestParam(value = "idCurso", required = false) List<Integer> cursosId,
			@RequestParam(value = "idMateria", required = false) List<Integer> materiasId,
			@RequestParam(value = "file", required = false) MultipartFile file, RedirectAttributes ra) {

		try {
			Usuario u = usuarioService.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

			u.setNombres(params.get("nombre"));
			u.setApellidos(params.get("apellido"));
			u.setEmail(params.get("email"));
			u.setDocumento(params.get("documento"));

			if (params.get("estado") != null)
				u.setEstado(Usuario.EstadoUsuario.valueOf(params.get("estado")));

			if (file != null && !file.isEmpty())
				u.setFoto(usuarioService.guardarImagen(file, u.getFoto()));

			usuarioService.actualizarAsignacionesDocente(u, cursosId, materiasId);
			usuarioService.guardarUsuario(u);

			ra.addFlashAttribute("success", "Usuario actualizado");

		} catch (Exception e) {
			ra.addFlashAttribute("error", "Error: " + e.getMessage());
		}

		return "redirect:/admin/home";
	}

	// =====================
	// AGREGAR DOCENTE
	// =====================
	@PostMapping("/docente/add")
	public String guardarDocente(@Validated @ModelAttribute("docenteForm") Usuario docente, BindingResult result,
			@RequestParam(value = "file", required = false) MultipartFile file, RedirectAttributes ra,
			HttpSession session) {

		if (!validarSesionAdmin(session))
			return "redirect:/usuario/sesion";

		if (result.hasErrors()) {
			ra.addFlashAttribute("error", "Datos inválidos");
			return "redirect:/admin/home";
		}

		try {
			Rol rolDocente = rolService.findByTipoRol("DOCENTE");
			docente.setRol(rolDocente);
			docente.setEstado(Usuario.EstadoUsuario.ACTIVO);

			usuarioService.guardarDocente(docente, file);
			ra.addFlashAttribute("success", "Docente registrado");

		} catch (Exception e) {
			ra.addFlashAttribute("error", "Error: " + e.getMessage());
		}

		return "redirect:/admin/home";
	}

	// ===================== LISTAR ESTUDIANTES =====================
	@GetMapping("/estudiantes/listar-json")
	@ResponseBody
	public List<Estudiante> listarEstudiantesJson() {
		return estudianteService.findAll();
	}

	@GetMapping("/estudiantes")
	public String listarEstudiantes(Model model) {
		model.addAttribute("listaEstudiantes", estudianteService.findAll());
		model.addAttribute("listaCursos", cursoService.findAll());
		return "estudiantes/home";
	}

	// ===================== AGREGAR ESTUDIANTE =====================
	@PostMapping(value = "/estudiantes/agregar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@ResponseBody
	public ResponseEntity<?> agregarEstudiante(@RequestParam("nombres") String nombres,
			@RequestParam("apellidos") String apellidos, @RequestParam("documento") String documento,
			@RequestParam("tipoDocumento") String tipoDocumento, @RequestParam("email") String email,
			@RequestParam("password") String password, @RequestParam("celular") String celular,
			@RequestParam("direccion") String direccion, @RequestParam("cursoId") Integer cursoId,
			@RequestParam(value = "file", required = false) MultipartFile file) {

		try {
			Curso curso = cursoService.findById(cursoId).orElseThrow(() -> new RuntimeException("Curso no encontrado"));

			// Crear usuario
			Usuario usuario = new Usuario();
			usuario.setNombres(nombres);
			usuario.setApellidos(apellidos);
			usuario.setDocumento(documento);
			usuario.setTipoDoc(tipoDocumento);
			usuario.setEmail(email);
			usuario.setCelular(celular);
			usuario.setDireccion(direccion);
			usuario.setPassword(password);
			usuario.setRol(rolService.findByTipoRol("ESTUDIANTE"));

			usuario = usuarioService.save(usuario);

			// Crear estudiante
			Estudiante est = new Estudiante();
			est.setNombres(nombres);
			est.setApellidos(apellidos);
			est.setDocumento(documento);
			est.setTipoDoc(tipoDocumento);
			est.setEmail(email);
			est.setCelular(celular);
			est.setDireccion(direccion);
			est.setCurso(curso);
			est.setUsuario(usuario);
			est.setEstado(Estudiante.EstadoEstudiante.ACTIVO);
			est.setPassword(usuario.getPassword());
			est.setRol(rolService.findByTipoRol("ESTUDIANTE"));

			if (file != null && !file.isEmpty())
				estudianteService.guardarFoto(est, file);
			else
				est.setFoto("default.jpg");

			estudianteService.save(est);

			return ResponseEntity.ok(Map.of("success", "Estudiante creado"));

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
		}
	}

	// ===================== EDITAR ESTUDIANTE =====================
	@GetMapping("/estudiantes/{id}")
	@ResponseBody
	public ResponseEntity<?> obtenerEstudiantePorId(@PathVariable Integer id, HttpSession session) {

		if (!validarSesionAdmin(session)) {
			return ResponseEntity.status(401).body("No autorizado");
		}

		Estudiante e = estudianteService.buscarPorId(id);
		if (e == null)
			return ResponseEntity.notFound().build();

		// 🔥 No devolver entidad, usar DTO:
		return ResponseEntity.ok(new EstudianteForm(e));
	}

	@PostMapping(value = "/estudiantes/update/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@ResponseBody
	public ResponseEntity<?> actualizarEstudiante(

			@PathVariable Integer id, @RequestParam("nombres") String nombres,
			@RequestParam("apellidos") String apellidos, @RequestParam("documento") String documento,
			@RequestParam("tipoDoc") String tipoDoc, @RequestParam("email") String email,
			@RequestParam("celular") String celular, @RequestParam("direccion") String direccion,
			@RequestParam("idCurso") Integer idCurso,
			@RequestParam(value = "password", required = false) String password,
			@RequestParam(value = "file", required = false) MultipartFile file) {

		try {
			// Buscar estudiante + usuario
			Estudiante est = estudianteService.buscarPorId(id);
			if (est == null)
				return ResponseEntity.notFound().build();

			Usuario usuario = est.getUsuario();

			// Buscar curso
			Curso curso = cursoService.findById(idCurso).orElseThrow(() -> new RuntimeException("Curso no encontrado"));

			// ======== Actualizar Usuario ========
			usuario.setNombres(nombres);
			usuario.setApellidos(apellidos);
			usuario.setDocumento(documento);
			usuario.setTipoDoc(tipoDoc);
			usuario.setEmail(email);
			usuario.setCelular(celular);
			usuario.setDireccion(direccion);

			if (password != null && !password.isBlank()) {
				usuario.setPassword(password);
			}

			usuarioService.save(usuario);

			// ======== Actualizar Estudiante ========
			est.setNombres(nombres);
			est.setApellidos(apellidos);
			est.setDocumento(documento);
			est.setTipoDoc(tipoDoc);
			est.setEmail(email);
			est.setCelular(celular);
			est.setDireccion(direccion);
			est.setCurso(curso);

			// Mantener sincronización
			if (password != null && !password.isBlank()) {
				est.setPassword(password);
			}

			// Foto
			if (file != null && !file.isEmpty()) {
				estudianteService.guardarFoto(est, file);
			}

			estudianteService.save(est);

			// Devolver DTO único y plano (sin LAZY)
			return ResponseEntity.ok(Map.of("success", true, "estudiante", new EstudianteForm(est)));

		} catch (Exception ex) {
			return ResponseEntity.internalServerError().body(Map.of("success", false, "error", ex.getMessage()));
		}
	}

	// ===================== BUSCAR ESTUDIANTE =====================
	@GetMapping("/estudiantes/buscar")
	@ResponseBody
	public ResponseEntity<?> buscarEstudiante(@RequestParam String filtro) {
		try {
			return ResponseEntity.ok(estudianteService.buscarPorNombreODocumento(filtro));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
		}
	}

	// ===================== OBSERVACIÓN =====================

	// ===================== VER ESTUDIANTE =====================
	@GetMapping("/estudiantes/{id}/ver")
	@ResponseBody
	public ResponseEntity<?> verEstudiante(@PathVariable Integer id) {

		Estudiante e = estudianteService.buscarPorId(id);
		if (e == null)
			return ResponseEntity.notFound().build();

		Map<String, Object> dto = new HashMap<>();
		dto.put("id", e.getIdEstudiante());
		dto.put("nombres", e.getNombres());
		dto.put("apellidos", e.getApellidos());
		dto.put("documento", e.getDocumento());
		dto.put("email", e.getEmail());
		dto.put("celular", e.getCelular() != null ? e.getCelular() : "N/A");
		dto.put("direccion", e.getDireccion() != null ? e.getDireccion() : "N/A");
		dto.put("curso", e.getCurso() != null ? e.getCurso().getNombreDelCurso() : "Sin curso");
		dto.put("foto", e.getFoto() != null ? e.getFoto() : "default.jpg");
		dto.put("estado", e.getEstado() != null ? e.getEstado().name() : "INACTIVO");

		return ResponseEntity.ok(dto);
	}

	@PostMapping("/estudiantes/importar")
	@ResponseBody
	public ResponseEntity<String> importarEstudiantes(@RequestParam("file") MultipartFile file) {

		try {
			List<Estudiante> lista = estudianteService.importarDesdeExcel(file);

			return ResponseEntity.ok("Se importaron " + lista.size() + " estudiantes correctamente");

		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Error: " + e.getMessage());
		}
	}

	// ===================== LISTADO DE USUARIOS =====================
	@GetMapping("/usuarios")
	public String listarUsuarios(Model model, HttpSession session) {
		if (!validarSesionAdmin(session))
			return "redirect:/usuario/sesion";

		model.addAttribute("usuarios", usuarioService.findAll());
		model.addAttribute("roles", rolService.findAll());
		return "admin/usuarios";
	}

	// =====================================================
	// 🚀 SECCIÓN COMPLETA DE CURSOS – FINAL Y OPTIMIZADA
	// =====================================================

	// 1. LISTAR CARDS (FRONT)
	@GetMapping("/cursos/cards")
	@ResponseBody
	public ResponseEntity<?> listarCursosParaCards() {
		try {
			return ResponseEntity.ok(cursoService.findAll().stream()
					.map(c -> new CursoDTO(c, cursoService.contarEstudiantes(c.getIdCurso()))).toList());
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
		}
	}

	// 2. GUARDAR CURSO
	@PostMapping("/cursos/guardar")
	@ResponseBody
	public ResponseEntity<?> guardarCurso(@RequestParam String nombreDelCurso,
			@RequestParam(defaultValue = "ACTIVO") String estado) {

		try {
			Curso curso = new Curso();
			curso.setNombreDelCurso(nombreDelCurso);
			curso.setEstado(Curso.EstadoCurso.valueOf(estado));

			cursoService.save(curso);

			Long cantidad = cursoService.contarEstudiantes(curso.getIdCurso());
			CursoDTO dto = new CursoDTO(curso, cantidad);

			return ResponseEntity.ok(Map.of("success", true, "curso", dto));

		} catch (Exception ex) {
			return ResponseEntity.internalServerError().body(Map.of("success", false, "error", ex.getMessage()));
		}
	}

	// 3. DETALLES (Modal Ver Curso)
	@GetMapping("/cursos/{id}/detalles")
	@ResponseBody
	public ResponseEntity<?> obtenerDetallesCurso(@PathVariable Integer id) {
		try {
			Curso curso = cursoService.findById(id).orElseThrow(() -> new RuntimeException("Curso no encontrado"));

			List<EstudianteCursoDTO> ests = estudianteService.findByCursoId(id).stream().map(EstudianteCursoDTO::new)
					.toList();

			return ResponseEntity.ok(Map.of("idCurso", curso.getIdCurso(), "nombreDelCurso", curso.getNombreDelCurso(),
					"estado", curso.getEstado().name(), "cantidadEstudiantes", ests.size(), "estudiantes", ests));

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
		}
	}

	// 4. OBTENER PARA EDITAR CURSO
	@GetMapping("/cursos/{idCurso}")
	@ResponseBody
	public ResponseEntity<?> obtenerCursoPorId(@PathVariable Integer idCurso) {

		try {
			Curso curso = cursoService.findById(idCurso).orElseThrow(() -> new RuntimeException("Curso no encontrado"));

			List<EstudianteCursoDTO> ests = estudianteService.findByCursoId(idCurso).stream()
					.map(EstudianteCursoDTO::new).toList();

			return ResponseEntity.ok(Map.of("idCurso", curso.getIdCurso(), "nombreDelCurso", curso.getNombreDelCurso(),
					"estado", curso.getEstado().name(), "cantidadEstudiantes", ests.size(), "estudiantes", ests));

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
		}
	}

	// 5. ACTUALIZAR CURSO
	@PostMapping("/cursos/update")
	@ResponseBody
	public ResponseEntity<?> actualizarCurso(@RequestBody CursoDTO dto) {
		try {
			cursoService.updateCurso(dto);
			return ResponseEntity.ok(Map.of("success", true));

		} catch (Exception ex) {
			return ResponseEntity.internalServerError().body(Map.of("success", false, "error", ex.getMessage()));
		}
	}

	// 6. CAMBIAR CURSO DE ESTUDIANTE
	@PostMapping("/cursos/cambiar-estudiante")
	@ResponseBody
	public ResponseEntity<?> cambiarCursoEstudiante(@RequestBody EstudianteCursoDTO dto) {

		try {
			estudianteService.cambiarCurso(dto.getIdEstudiante(), dto.getIdCurso());

			return ResponseEntity.ok(Map.of("success", true, "message", "Estudiante cambiado con éxito"));

		} catch (RuntimeException ex) {

			return ResponseEntity.badRequest().body(Map.of("success", false, "message", ex.getMessage()));
		}
	}

	// ============================
	// LISTAR EVENTOS
	// ============================
	@GetMapping("/eventos/listar")
	@ResponseBody
	public List<Eventos> listar() {
		return eventosService.listar();
	}

	// ============================
	// CREAR O EDITAR EVENTO
	// ============================
	@PostMapping("/eventos/guardar")
	@ResponseBody
	public ResponseEntity<?> guardar(@RequestBody Eventos ev) {

		eventosService.guardar(ev);

		return ResponseEntity.ok(ev);
	}

	// ============================
	// LISTAR PARA BLOG
	// ============================
	@GetMapping("/eventos/blog")
	public List<Eventos> listarEventosParaBlog() {
		return eventosService.listar();
	}

	@GetMapping("/eventos/categoria/{cat}")
	@ResponseBody
	public List<Eventos> filtrarPorCategoria(@PathVariable String cat) {

		Eventos.Categoria categoria = Eventos.Categoria.valueOf(cat.toUpperCase());

		return eventosService.buscarPorCategoria(categoria);
	}

	// ============================
	// OBTENER EVENTO POR ID
	// ============================
	@GetMapping("/eventos/{id}")
	@ResponseBody
	public ResponseEntity<?> obtener(@PathVariable Long id) {
		return ResponseEntity.ok(eventosService.buscarPorId(id).orElse(null));
	}

	// ============================
	// ELIMINAR EVENTO
	// ============================
	@DeleteMapping("/eventos/{id}")
	@ResponseBody
	public ResponseEntity<?> eliminar(@PathVariable Long id) {
		eventosService.eliminar(id);
		return ResponseEntity.ok().build();
	}

	// ============================
	// SUBIR MULTIMEDIA
	// ============================
	@PostMapping("/eventos/{id}/media")
	@ResponseBody
	public ResponseEntity<?> subirMedia(@PathVariable Long id,
			@RequestParam(value = "fotos", required = false) List<MultipartFile> fotos,
			@RequestParam(value = "videos", required = false) List<MultipartFile> videos) {

		try {
			Eventos evento = eventosService.buscarPorId(id)
					.orElseThrow(() -> new RuntimeException("Evento no encontrado"));

			// Carpeta donde se guardarán imágenes
			String uploadDir = "src/main/resources/static/eventos/";

			// Guardar IMÁGENES
			if (fotos != null) {
				for (MultipartFile foto : fotos) {
					if (!foto.isEmpty()) {
						String nombre = UUID.randomUUID() + "_" + foto.getOriginalFilename();
						Path ruta = Paths.get(uploadDir + nombre);
						Files.copy(foto.getInputStream(), ruta);

						evento.getFotos().add("/eventos/" + nombre);
					}
				}
			}

			// Guardar VIDEOS
			if (videos != null) {
				for (MultipartFile video : videos) {
					if (!video.isEmpty()) {
						String nombre = UUID.randomUUID() + "_" + video.getOriginalFilename();
						Path ruta = Paths.get(uploadDir + nombre);
						Files.copy(video.getInputStream(), ruta);

						evento.getVideos().add("/eventos/" + nombre);
					}
				}
			}

			eventosService.guardar(evento);
			return ResponseEntity.ok("Multimedia guardada correctamente");

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
		}
	}

}
