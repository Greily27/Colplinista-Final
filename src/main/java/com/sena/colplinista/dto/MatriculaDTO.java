package com.sena.colplinista.dto;

import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public class MatriculaDTO {

	// ======================================================
	// OBJETOS ANIDADOS (NECESARIOS PARA THYMELEAF Y SERVICE)
	// ======================================================
	private EstudianteForm estudiante = new EstudianteForm(); // ← SOLUCIÓN A ERROR #1
	private CursoDTO curso = new CursoDTO(); // ← SOLUCIÓN A ERROR #2

	// ======================================================
	// DATOS DEL ACUDIENTE / TUTOR
	// ======================================================
	private String nombreTutor;
	private String documentoTutor;
	private String telefonoTutor;
	private String emailTutor;
	private String ocupacionTutor;

	// ======================================================
	// INFORMACIÓN ADICIONAL
	// ======================================================
	private String observaciones;
	private Integer yearAcademic;

	// ======================================================
	// DOCUMENTOS A SUBIR
	// ======================================================
	private List<MultipartFile> documentos;

	// ======================================================
	// GETTERS & SETTERS OBLIGATORIOS
	// ======================================================

	public EstudianteForm getEstudiante() {
		return estudiante;
	}

	public void setEstudiante(EstudianteForm estudiante) {
		this.estudiante = estudiante;
	}

	public CursoDTO getCurso() {
		return curso;
	}

	public void setCurso(CursoDTO curso) {
		this.curso = curso;
	}

	public String getNombreTutor() {
		return nombreTutor;
	}

	public void setNombreTutor(String nombreTutor) {
		this.nombreTutor = nombreTutor;
	}

	public String getDocumentoTutor() {
		return documentoTutor;
	}

	public void setDocumentoTutor(String documentoTutor) {
		this.documentoTutor = documentoTutor;
	}

	public String getTelefonoTutor() {
		return telefonoTutor;
	}

	public void setTelefonoTutor(String telefonoTutor) {
		this.telefonoTutor = telefonoTutor;
	}

	public String getEmailTutor() {
		return emailTutor;
	}

	public void setEmailTutor(String emailTutor) {
		this.emailTutor = emailTutor;
	}

	public String getOcupacionTutor() {
		return ocupacionTutor;
	}

	public void setOcupacionTutor(String ocupacionTutor) {
		this.ocupacionTutor = ocupacionTutor;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public Integer getYearAcademic() {
		return yearAcademic;
	}

	public void setYearAcademic(Integer yearAcademic) {
		this.yearAcademic = yearAcademic;
	}

	public List<MultipartFile> getDocumentos() {
		return documentos;
	}

	public void setDocumentos(List<MultipartFile> documentos) {
		this.documentos = documentos;
	}
}
