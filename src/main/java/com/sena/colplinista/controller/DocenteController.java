package com.sena.colplinista.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sena.colplinista.dto.ObservadorDTO;
import com.sena.colplinista.model.Asistencia;
import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Materia;
import com.sena.colplinista.model.Observador;
import com.sena.colplinista.model.Usuario;
import com.sena.colplinista.repository.IAsistenciaRepository;
import com.sena.colplinista.repository.ICursoRepository;
import com.sena.colplinista.repository.IMateriaRepository;
import com.sena.colplinista.repository.IObservadorRepository;
import com.sena.colplinista.repository.IUsuarioRepository;
import com.sena.colplinista.service.IEstudianteService;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

@Controller
@RequestMapping("/docente")
public class DocenteController {

	@Autowired
	private IUsuarioRepository usuarioRepository;

	@Autowired
	private ICursoRepository cursoRepository;

	@Autowired
	private IEstudianteService estudianteRepository;

	@Autowired
	private IObservadorRepository observadorRepository;

	@Autowired
	private IMateriaRepository materiaRepository;

	@Autowired
	private IAsistenciaRepository asistenciaRepository;

	@GetMapping("")
	public String home(HttpSession session, Model model) {

		Usuario usuarioSession = (Usuario) session.getAttribute("usuarioLogueado");
		if (usuarioSession == null) {
			return "redirect:/login";
		}

		Usuario usuario = usuarioRepository.findUsuarioCompleto(usuarioSession.getIdUsuario()).orElse(usuarioSession);

		if (usuario.getRol() == null || !"DOCENTE".equalsIgnoreCase(usuario.getRol().getTipoRol())) {
			return "redirect:/";
		}

		model.addAttribute("usuario", usuario);

		int totalCursos = usuario.getCursos() != null ? usuario.getCursos().size() : 0;
		model.addAttribute("totalCursos", totalCursos);

		int totalEstudiantes = 0;
		if (usuario.getCursos() != null) {
			for (Curso curso : usuario.getCursos()) {
				Long cantidad = cursoRepository.contarEstudiantesPorCurso(curso.getIdCurso());
				totalEstudiantes += cantidad.intValue();
			}
		}
		model.addAttribute("totalEstudiantes", totalEstudiantes);

		// ⬇⬇ CORRECCIÓN IMPORTANTE ⬇⬇

		model.addAttribute("cursos", usuario.getCursos()); // Para modal crear/editar
		model.addAttribute("cursosList", usuario.getCursos()); // Para filtros

		model.addAttribute("observaciones", observadorRepository.findByUsuarioIdUsuario(usuario.getIdUsuario()));

		return "docente/docente";
	}

	// ============================================================
	// ACTUALIZAR PERFIL DEL DOCENTE
	// ============================================================
	@PostMapping("/actualizar-perfil/{id}")
	public String actualizarPerfilDocente(@PathVariable Integer id, @RequestParam String nombres,
			@RequestParam String apellidos, @RequestParam String email, @RequestParam String celular,
			@RequestParam String direccion, @RequestParam(required = false) MultipartFile file, HttpSession session,
			RedirectAttributes ra) {

		try {
			Usuario u = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

			u.setNombres(nombres);
			u.setApellidos(apellidos);
			u.setEmail(email);
			u.setCelular(celular);
			u.setDireccion(direccion);

			// Guardar foto si la sube
			if (file != null && !file.isEmpty()) {

				String fileName = "user_" + u.getIdUsuario() + ".jpg";
				Path uploadPath = Paths.get("src/main/resources/static/images");

				if (!Files.exists(uploadPath)) {
					Files.createDirectories(uploadPath);
				}

				Path filePath = uploadPath.resolve(fileName);
				Files.write(filePath, file.getBytes());

				u.setFoto(fileName);
			}

			usuarioRepository.save(u);

			session.setAttribute("usuarioLogueado", u);
			ra.addFlashAttribute("success", "Perfil actualizado correctamente");

		} catch (Exception e) {
			ra.addFlashAttribute("error", "Error al actualizar perfil: " + e.getMessage());
		}

		return "redirect:/docente";
	}

	@GetMapping("/estudiantes-por-curso")
	@ResponseBody
	public List<Map<String, Object>> obtenerEstudiantesPorCurso(@RequestParam Integer idCurso) {

		List<Estudiante> estudiantes = estudianteRepository.findByCursoIdCurso(idCurso);

		List<Map<String, Object>> resultado = new ArrayList<>();

		for (Estudiante e : estudiantes) {
			Map<String, Object> data = new HashMap<>();
			data.put("id", e.getIdEstudiante());
			data.put("nombre", e.getNombres() + " " + e.getApellidos());
			data.put("documento", e.getDocumento());
			data.put("foto", e.getFoto()); // ← agregamos FOTO
			resultado.add(data);
		}

		return resultado;
	}

	@GetMapping("/materias-del-docente")
	@ResponseBody
	public List<Map<String, Object>> obtenerMateriasDelDocente(Principal principal) {

		Usuario usuario = usuarioRepository.findByDocumento(principal.getName())
				.orElseThrow(() -> new RuntimeException("Docente no encontrado"));

		List<Map<String, Object>> resultado = new ArrayList<>();

		for (Materia m : usuario.getMaterias()) {
			Map<String, Object> map = new HashMap<>();
			map.put("idMateria", m.getIdMateria());
			map.put("nombreMateria", m.getMateria());
			map.put("idCurso", m.getCurso().getIdCurso());
			map.put("nombreCurso", m.getCurso().getNombreDelCurso());
			resultado.add(map);
		}

		return resultado;
	}

	// ---------------------------------------------------------
	// UTILIDAD PARA ACTUALIZAR SOLO SI EL DATO NO ES NULO O VACÍO
	// ---------------------------------------------------------
	private <T> void actualizarCampo(java.util.function.Consumer<T> setter, T valor) {
		if (valor != null) {

			if (valor instanceof String) {
				String texto = (String) valor;
				if (!texto.trim().isEmpty()) {
					setter.accept(valor);
				}
			} else {
				setter.accept(valor);
			}
		}
	}

	@PostMapping("/observador/crear")
	public String crearObservador(@RequestParam("descripcion") String descripcion, @RequestParam("fecha") String fecha,
			@RequestParam("categoria") String categoria, @RequestParam("idEstudiante") Integer idEstudiante,
			@RequestParam("idCurso") Integer idCurso, Principal principal, RedirectAttributes redirect) {

		Usuario usuario = usuarioRepository.findByDocumento(principal.getName())
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

		Observador obs = new Observador();

		obs.setUsuario(usuario);
		obs.setEstudiante(estudianteRepository.findById(idEstudiante).orElse(null));
		obs.setCurso(cursoRepository.findById(idCurso).orElse(null));

		// SOLO GUARDAMOS SI NO SON VACÍOS
		actualizarCampo(obs::setDescripcion, descripcion);
		actualizarCampo(obs::setFecha, fecha);
		actualizarCampo(obs::setCategoria, categoria);

		observadorRepository.save(obs);

		redirect.addFlashAttribute("success", "Observación creada correctamente");
		return "redirect:/docente";
	}

	@PostMapping("/observador/actualizar")
	public String actualizarObservacion(@RequestParam Integer idObservador, @RequestParam Integer idEstudiante,
			@RequestParam Integer idCurso, @RequestParam String fecha, @RequestParam String categoria,
			@RequestParam String descripcion, RedirectAttributes redirect) {

		Observador obs = observadorRepository.findById(idObservador)
				.orElseThrow(() -> new RuntimeException("Observación no encontrada"));

		Estudiante estudiante = estudianteRepository.findById(idEstudiante)
				.orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

		Curso curso = cursoRepository.findById(idCurso).orElseThrow(() -> new RuntimeException("Curso no encontrado"));

		obs.setEstudiante(estudiante);
		obs.setCurso(curso);

		// 🔥 AHORA SOLO SE ACTUALIZAN CAMPOS NO VACÍOS
		actualizarCampo(obs::setFecha, fecha);
		actualizarCampo(obs::setCategoria, categoria);
		actualizarCampo(obs::setDescripcion, descripcion);

		observadorRepository.save(obs);

		redirect.addFlashAttribute("success", "Observación actualizada correctamente");
		return "redirect:/docente";
	}

	@GetMapping("/observador/eliminar/{id}")
	public String eliminarObservacion(@PathVariable Integer id, RedirectAttributes redirect) {

		if (!observadorRepository.existsById(id)) {
			redirect.addFlashAttribute("error", "La observación no existe");
			return "redirect:/docente";
		}

		observadorRepository.deleteById(id);
		redirect.addFlashAttribute("success", "Observación eliminada correctamente");

		return "redirect:/docente";
	}

	@GetMapping("/observador/obtener/{id}")
	@ResponseBody
	public ObservadorDTO cargarObservacion(@PathVariable Integer id) {

		Observador obs = observadorRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Observación no encontrada"));

		return new ObservadorDTO(obs.getIdObservador(), obs.getEstudiante().getIdEstudiante(),
				obs.getCurso().getIdCurso(),
				obs.getEstudiante().getNombres() + " " + obs.getEstudiante().getApellidos(),
				obs.getCurso().getNombreDelCurso(), obs.getFecha(), obs.getCategoria(), obs.getDescripcion());
	}

	@GetMapping("/asistencia/materias")
	@ResponseBody
	@Transactional
	public List<Map<String, Object>> obtenerMateriasDocente(Principal principal) {

		Usuario usuario = usuarioRepository.cargarUsuarioConMaterias(principal.getName())
				.orElseThrow(() -> new RuntimeException("Docente no encontrado"));

		List<Map<String, Object>> data = new ArrayList<>();

		for (Materia m : usuario.getMaterias()) {
			Map<String, Object> map = new HashMap<>();
			map.put("idMateria", m.getIdMateria());
			map.put("nombreMateria", m.getMateria());
			map.put("idCurso", m.getCurso().getIdCurso());
			map.put("nombreCurso", m.getCurso().getNombreDelCurso());
			data.add(map);
		}

		return data;
	}

	@PostMapping("/asistencia/registrar")
	public ResponseEntity<?> registrarAsistencia(@RequestParam Integer idMateria, @RequestParam Integer idEstudiante,
			@RequestParam Asistencia.TipoAsistencia tipo,
			@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date fecha) {

		Materia materia = materiaRepository.findById(idMateria)
				.orElseThrow(() -> new RuntimeException("Materia no encontrada"));

		Estudiante estudiante = estudianteRepository.findById(idEstudiante)
				.orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

		// ⛔ Evita duplicados
		Asistencia existente = asistenciaRepository.findByMateriaIdMateriaAndEstudianteIdEstudianteAndFecha(idMateria,
				idEstudiante, fecha);

		Asistencia asistencia;

		if (existente != null) {
			// 🔄 Si ya existe, actualizar
			asistencia = existente;
		} else {
			// ➕ Crear nueva
			asistencia = new Asistencia();
			asistencia.setMateria(materia);
			asistencia.setEstudiante(estudiante);
			asistencia.setFecha(fecha);
		}

		asistencia.setTipoAsistencia(tipo);

		asistenciaRepository.save(asistencia);

		return ResponseEntity.ok("Asistencia guardada");
	}

}
