package com.sena.colplinista.service;

import com.sena.colplinista.dto.MatriculaDTO;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Matricula;
import com.sena.colplinista.repository.ICursoRepository;
import com.sena.colplinista.repository.IEstudianteRepository;
import com.sena.colplinista.repository.IMatriculaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class MatriculaServiceImplement implements IMatriculaService {

	@Autowired
	private IMatriculaRepository matriculaRepository;

	@Autowired
	private IEstudianteRepository estudianteRepository;

	@Autowired
	private ICursoRepository cursoRepository;

	@Autowired
	private CloudinaryService cloudinaryService;

	// ================================
	// CRUD
	// ================================

	@Override
	public List<Matricula> findAll() {
		return matriculaRepository.findAll();
	}

	@Override
	public Optional<Matricula> findById(Integer id) {
		return matriculaRepository.findById(id);
	}

	@Override
	public Matricula save(Matricula matricula) {
		Matricula saved = matriculaRepository.save(matricula);
		System.out.println("🔥 Matrícula guardada. ID: " + saved.getIdMatricula());
		return saved;
	}

	@Override
	public void deleteById(Integer id) {
		matriculaRepository.deleteById(id);
	}

	@Override
	public Optional<Matricula> findByEstudiante(Estudiante estudiante) {
		return matriculaRepository.findByEstudiante(estudiante);
	}

	@Override
	public List<Matricula> findByYearAcademic(Integer yearAcademic) {
		return matriculaRepository.findByYearAcademic(yearAcademic);
	}

	// ================================
	// REGISTRAR MATRÍCULA COMPLETA
	// ================================
	@Override
	@Transactional
	public void registrar(MatriculaDTO dto, List<MultipartFile> documentos) {

		try {
			// 1️⃣ BUSCAR ESTUDIANTE EXISTENTE
			Estudiante est = estudianteRepository.findByDocumento(dto.getEstudiante().getDocumento());

			if (est == null) {
				est = new Estudiante();
			}

			// 1.1️⃣ ACTUALIZAR SOLO CAMPOS NO NULL / NO VACÍOS
			actualizarCampo(est::setNombres, dto.getEstudiante().getNombres());
			actualizarCampo(est::setApellidos, dto.getEstudiante().getApellidos());
			actualizarCampo(est::setDocumento, dto.getEstudiante().getDocumento());
			actualizarCampo(est::setTipoDoc, dto.getEstudiante().getTipoDoc());
			actualizarCampo(est::setEmail, dto.getEstudiante().getEmail());
			actualizarCampo(est::setCelular, dto.getEstudiante().getCelular());
			actualizarCampo(est::setDireccion, dto.getEstudiante().getDireccion());

			// Guardar estudiante con datos actualizados
			estudianteRepository.save(est);

			// 2️⃣ CREAR MATRÍCULA
			Matricula matricula = new Matricula();
			matricula.setEstudiante(est);
			matricula.setCurso(cursoRepository.findById(dto.getCurso().getIdCurso())
					.orElseThrow(() -> new RuntimeException("Curso no encontrado")));

			actualizarCampo(matricula::setNombreTutor, dto.getNombreTutor());
			actualizarCampo(matricula::setDocumentoTutor, dto.getDocumentoTutor());
			actualizarCampo(matricula::setTelefonoTutor, dto.getTelefonoTutor());
			actualizarCampo(matricula::setEmailTutor, dto.getEmailTutor());
			actualizarCampo(matricula::setOcupacionTutor, dto.getOcupacionTutor());
			actualizarCampo(matricula::setObservaciones, dto.getObservaciones());

			matricula.setFechaMatricula(new Date());
			matricula.setYearAcademic(dto.getYearAcademic());

			matriculaRepository.save(matricula);

			// 3️⃣ SUBIR DOCUMENTOS
			List<String> urls = new ArrayList<>();

			if (documentos != null && !documentos.isEmpty()) {

				String carpeta = "matriculas/" + est.getDocumento();

				for (MultipartFile doc : documentos) {
					if (!doc.isEmpty()) {
						String url = cloudinaryService.uploadFile(doc, carpeta);
						urls.add(url);
					}
				}
			}

			// Guardar URLs
			matricula.setDocumentos(urls);
			matriculaRepository.save(matricula);

		} catch (Exception e) {
			throw new RuntimeException("Error registrando matrícula: " + e.getMessage(), e);
		}
	}

	// ================================
	// ACTUALIZAR ESTADO DEL SEGURO
	// ================================
	@Override
	@Transactional
	public void marcarPagoComoExitoso(Integer idMatricula, String referenciaPago) {

		Matricula matricula = matriculaRepository.findById(idMatricula)
				.orElseThrow(() -> new RuntimeException("No existe matrícula con ID: " + idMatricula));

		matricula.setEstadoSeguro(Matricula.EstadoSeguro.PAGO);
		matricula.setReferenciaPago(referenciaPago);
		matricula.setFechaPagoSeguro(new Date());

		matriculaRepository.save(matricula);

		System.out.println("✔ Pago registrado exitosamente.");
	}

	private void actualizarCampo(java.util.function.Consumer<String> setter, String valor) {
		if (valor != null && !valor.trim().isEmpty()) {
			setter.accept(valor);
		}
	}

}
