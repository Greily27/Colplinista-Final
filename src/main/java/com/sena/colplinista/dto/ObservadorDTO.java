package com.sena.colplinista.dto;

public class ObservadorDTO {

	private Integer idObservador;
	private Integer idEstudiante;
	private Integer idCurso;
	private String nombreEstudiante;
	private String nombreCurso;
	private String fecha;
	private String categoria;
	private String descripcion;

	public ObservadorDTO(Integer idObservador, Integer idEstudiante, Integer idCurso, String nombreEstudiante,
			String nombreCurso, String fecha, String categoria, String descripcion) {
		this.idObservador = idObservador;
		this.idEstudiante = idEstudiante;
		this.idCurso = idCurso;
		this.nombreEstudiante = nombreEstudiante;
		this.nombreCurso = nombreCurso;
		this.fecha = fecha;
		this.categoria = categoria;
		this.descripcion = descripcion;
	}

	// Getters y Setters

	public Integer getIdObservador() {
		return idObservador;
	}

	public void setIdObservador(Integer idObservador) {
		this.idObservador = idObservador;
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

	public String getNombreEstudiante() {
		return nombreEstudiante;
	}

	public void setNombreEstudiante(String nombreEstudiante) {
		this.nombreEstudiante = nombreEstudiante;
	}

	public String getNombreCurso() {
		return nombreCurso;
	}

	public void setNombreCurso(String nombreCurso) {
		this.nombreCurso = nombreCurso;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
}
