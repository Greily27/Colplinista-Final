package com.sena.colplinista.service;

import com.sena.colplinista.dto.CursoDTO;
import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.Curso.EstadoCurso;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.repository.ICursoRepository;
import com.sena.colplinista.repository.IEstudianteRepository;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CursoServiceImplement implements ICursoService {

	@Autowired
	private ICursoRepository cursoRepository;
	private IEstudianteRepository estudianteRepository;
	private ICursoService cursoService;

	@Override
	public List<Curso> findAll() {
		return cursoRepository.findAll();
	}

	@Override
	public Optional<Curso> findById(Integer id) {
		return cursoRepository.findById(id);
	}

	@Override
	public Curso save(Curso curso) {
		return cursoRepository.save(curso);
	}

	@Override
	public void deleteById(Integer id) {
		cursoRepository.deleteById(id);
	}

	@Override
	public long count() {
		return cursoRepository.count();
	}

	@Override
	public Curso obtenerCursoPorId(Curso curso) {
		if (curso == null || curso.getIdCurso() == null) {
			return null;
		}
		return cursoRepository.findById(curso.getIdCurso()).orElse(null);
	}

	@Override
	public List<Curso> findAllById(List<Integer> idCursos) {
		return cursoRepository.findAllById(idCursos);
	}

	@Override
	public Curso findByNombreDelCurso(String nombre) {
		return cursoRepository.findByNombreDelCurso(nombre);
	}

	@Override
	public List<Curso> buscarPorId(List<Integer> cursosIds) {
		return cursoRepository.findAllById(cursosIds);
	}

	@Override
	public Long contarEstudiantes(Integer idCurso) {
		return cursoRepository.contarEstudiantesPorCurso(idCurso);
	}

	@Override
	public CursoDTO getCursoConEstudiantes(Integer idCurso) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateCurso(CursoDTO dto) {
		// TODO Auto-generated method stub

	}

	@Override
	public long contarEstudiantes(Object idCurso) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Transactional
	public void cambiarCurso(Integer idEstudiante, Integer nuevoCursoId) {

		Estudiante est = estudianteRepository.findById(idEstudiante)
				.orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

		Curso nuevo = cursoRepository.findById(nuevoCursoId)
				.orElseThrow(() -> new RuntimeException("Curso no encontrado"));

		// ❗ VALIDAR CURSO INACTIVO
		if (nuevo.getEstado() == EstadoCurso.INACTIVO) {
			throw new RuntimeException("Este curso está INACTIVO. No puedes agregar estudiantes.");
		}

		// ❗ VALIDAR CUPO
		Long cantidad = cursoService.contarEstudiantes(nuevoCursoId);
		if (cantidad >= 35) {
			throw new RuntimeException("Este curso ya tiene el máximo de 35 estudiantes.");
		}

		// ✔ Cambiar curso
		est.setCurso(nuevo);
		estudianteRepository.save(est);
	}

}
