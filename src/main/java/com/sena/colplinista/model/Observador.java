package com.sena.colplinista.model;

import jakarta.persistence.*;

@Entity
@Table(name = "observadores")
public class Observador {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idObservador;

	private String descripcion;
	private String fecha;
	private String categoria;

	// Relación con Usuario
	@ManyToOne
	@JoinColumn(name = "id_usuario")
	private Usuario usuario;

	// Relación con Estudiante
	@ManyToOne
	@JoinColumn(name = "id_estudiante")
	private Estudiante estudiante;

	// NUEVO: Relación con Curso
	@ManyToOne
	@JoinColumn(name = "id_curso")
	private Curso curso;

	// Constructor vacío
	public Observador() {
	}

	// Constructor con parámetros actualizado
	public Observador(String descripcion, String fecha, Usuario usuario, Estudiante estudiante, Curso curso,
			String categoria) {
		this.descripcion = descripcion;
		this.fecha = fecha;
		this.usuario = usuario;
		this.estudiante = estudiante;
		this.curso = curso;
		this.categoria = categoria;
	}

	// Getters y Setters
	public Integer getIdObservador() {
		return idObservador;
	}

	public void setIdObservador(Integer idObservador) {
		this.idObservador = idObservador;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Estudiante getEstudiante() {
		return estudiante;
	}

	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}

	public Curso getCurso() {
		return curso;
	}

	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	@Override
	public String toString() {
		return "Observador [idObservador=" + idObservador + ", descripcion=" + descripcion + ", fecha=" + fecha
				+ ", categoria=" + categoria + ", usuario=" + usuario + ", estudiante=" + estudiante + ", curso="
				+ curso + "]";
	}

}
