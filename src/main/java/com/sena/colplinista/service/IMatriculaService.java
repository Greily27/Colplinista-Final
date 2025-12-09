package com.sena.colplinista.service;

import com.sena.colplinista.dto.MatriculaDTO;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Matricula;
import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

public interface IMatriculaService {

	// CRUD básico
	List<Matricula> findAll();

	Optional<Matricula> findById(Integer id);

	// 🔥 ÚNICO método válido para guardar
	Matricula save(Matricula matricula);

	void deleteById(Integer id);

	// Búsqueda por estudiante
	Optional<Matricula> findByEstudiante(Estudiante estudiante);

	// Búsqueda por año escolar
	List<Matricula> findByYearAcademic(Integer yearAcademic);

	// Stripe
	void marcarPagoComoExitoso(Integer idMatricula, String referenciaPago);

	void registrar(MatriculaDTO dto, List<MultipartFile> documentos);
}
