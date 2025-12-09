package com.sena.colplinista.dto;

import com.sena.colplinista.model.Curso;

public class CursoDTO {

	private Integer idCurso;
	private String nombreDelCurso;
	private Long cantidadEstudiantes;
	private String estado; // 👈 traído desde la BD

	public CursoDTO() {
	}

	// Constructor SIMPLE (cuando no requieres cantidad)
	public CursoDTO(Curso curso) {
		this.idCurso = curso.getIdCurso();
		this.nombreDelCurso = curso.getNombreDelCurso();
		this.estado = curso.getEstado().name(); // ACTIVO / INACTIVO
		this.cantidadEstudiantes = null;
	}

	// Constructor COMPLETO (para cards)
	public CursoDTO(Curso curso, Long cantidadEstudiantes) {
		this.idCurso = curso.getIdCurso();
		this.nombreDelCurso = curso.getNombreDelCurso();
		this.estado = curso.getEstado().name();
		this.cantidadEstudiantes = cantidadEstudiantes;
	}

	// ===== GETTERS & SETTERS =====

	public Integer getIdCurso() {
		return idCurso;
	}

	public void setIdCurso(Integer idCurso) {
		this.idCurso = idCurso;
	}

	public String getNombreDelCurso() {
		return nombreDelCurso;
	}

	public void setNombreDelCurso(String nombreDelCurso) {
		this.nombreDelCurso = nombreDelCurso;
	}

	public Long getCantidadEstudiantes() {
		return cantidadEstudiantes;
	}

	public void setCantidadEstudiantes(Long cantidadEstudiantes) {
		this.cantidadEstudiantes = cantidadEstudiantes;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
}
