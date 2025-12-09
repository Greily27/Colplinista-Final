package com.sena.colplinista.service;

import com.sena.colplinista.dto.CursoDTO;
import com.sena.colplinista.model.Curso;
import java.util.List;
import java.util.Optional;

public interface ICursoService {

	List<Curso> findAll();

	Optional<Curso> findById(Integer id);

	Curso save(Curso curso);

	void deleteById(Integer id);

	long count();

	List<Curso> findAllById(List<Integer> idCursos);

	Curso findByNombreDelCurso(String nombre);

	Curso obtenerCursoPorId(Curso curso);

	List<Curso> buscarPorId(List<Integer> cursosIds);

	Long contarEstudiantes(Integer idCurso);

	CursoDTO getCursoConEstudiantes(Integer idCurso);

	void updateCurso(CursoDTO dto);

	long contarEstudiantes(Object idCurso);

	void cambiarCurso(Integer idEstudiante, Integer nuevoCursoId);

}
