package com.sena.colplinista.service;

import com.sena.colplinista.repository.IEstudianteRepository; // Asegúrate de usar el prefijo 'I' si es tu convención
import com.sena.colplinista.repository.ICursoRepository;
import com.sena.colplinista.repository.IUsuarioRepository; // Usamos tu interfaz
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

	private final IEstudianteRepository estudianteRepository;
	private final ICursoRepository cursoRepository;
	private final IUsuarioRepository usuarioRepository;

	// Define el nombre exacto del rol de Docente en tu base de datos
	private static final String ROL_DOCENTE = "DOCENTE";

	// Constructor con Inyección de Dependencias
	public DashboardService(IEstudianteRepository estudianteRepository, ICursoRepository cursoRepository,
			IUsuarioRepository usuarioRepository) {
		this.estudianteRepository = estudianteRepository;
		this.cursoRepository = cursoRepository;
		this.usuarioRepository = usuarioRepository;
	}

	public Map<String, Long> getEstadisticas() {
		Map<String, Long> stats = new HashMap<>();

		// 1. Conteo de Estudiantes (Asumiendo que IEstudianteRepository existe y hereda
		// count())
		stats.put("totalEstudiantes", estudianteRepository.count());

		// 2. Conteo de Docentes (Usuarios con Rol DOCENTE)
		// Usamos el método countByRol_TipoRol que acabamos de agregar
		stats.put("totalDocentes", usuarioRepository.countByRol_TipoRol(ROL_DOCENTE));

		// 3. Conteo de Cursos (Asumiendo que ICursoRepository existe y hereda count())
		stats.put("totalCursos", cursoRepository.count());

		return stats;
	}
}
