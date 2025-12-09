package com.sena.colplinista.dto;

import com.sena.colplinista.model.Estudiante;

public class EstudianteCursoDTO {

	private Integer idEstudiante;
	private Integer idCurso;
	private String documento;
	private String nombreCompleto;

	// 🔥 Constructor vacío requerido por Jackson
	public EstudianteCursoDTO() {
	}

	// Constructor para usar cuando envías datos al frontend
	public EstudianteCursoDTO(Estudiante e) {
		this.idEstudiante = e.getIdEstudiante();
		this.documento = e.getDocumento();
		this.nombreCompleto = e.getNombres() + " " + e.getApellidos();

		if (e.getCurso() != null) {
			this.idCurso = e.getCurso().getIdCurso();
		}
	}

	public Integer getIdEstudiante() {
		return idEstudiante;
	}

	public void setIdEstudiante(Integer idEstudiante) {
		this.idEstudiante = idEstudiante;
	}

	public Integer getIdCurso() {
		return idCurso;
	}

	public void setIdCurso(Integer idCurso) {
		this.idCurso = idCurso;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
}
