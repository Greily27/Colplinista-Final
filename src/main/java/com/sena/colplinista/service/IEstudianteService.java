package com.sena.colplinista.service;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Usuario;

import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

public interface IEstudianteService {

	List<Estudiante> findAll();

	Optional<Estudiante> findById(Integer id);

	Estudiante save(Estudiante estudiante);

	boolean existsByDocumento(String documento);

	List<Estudiante> buscarPorNombreODocumento(String filtro);

	List<Estudiante> findByCursoIdCurso(Integer idCurso);

	List<Estudiante> findEstudiantesActivosPorCurso(Integer idCurso);

	Long countByCursoIdCurso(Integer idCurso);

	Double findPromedioGeneralActivos();

	List<Estudiante> findEstudiantesConMejorPromedio();

	Estudiante buscarPorId(Integer idEstudiante);

	Optional<Estudiante> findByUsuarioIdUsuario(Integer idUsuario);

	void guardarFoto(Estudiante estudiante, MultipartFile file);

	void actualizarEstudiante(Integer id, Estudiante estudiante, MultipartFile file);

	Estudiante findByUsuarioId(Integer id);

	void actualizarConUsuario(Integer id, Estudiante estudiante, MultipartFile file, IRolService rolService,
			IUsuarioService usuarioService, ICursoService cursoService);

	void guardar(Estudiante est);

	List<Estudiante> importarDesdeExcel(MultipartFile file);

	void guardarLista(List<Estudiante> lista);

	List<Estudiante> findByCursoId(Integer idCurso);

	List<Estudiante> findByCurso(Integer idCurso);

	void cambiarCurso(Integer idEstudiante, Integer idCurso);

	Estudiante findByDocumento(String documento);

	Estudiante findByUsuario(Usuario usuario);
}
