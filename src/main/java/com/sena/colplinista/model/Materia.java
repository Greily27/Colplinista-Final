package com.sena.colplinista.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "materias")
public class Materia {

	public enum EstadoMateria {
		ACTIVO, INACTIVO
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idMateria;

	private String materia;

	@Enumerated(EnumType.STRING)
	private EstadoMateria estado;

	// ================== RELACIÓN CORRECTA CON CURSO ==================

	@ManyToOne
	@JoinColumn(name = "id_curso", nullable = false)
	private Curso curso;

	// ================== RELACIONES ==================

	@OneToMany(mappedBy = "materia", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<Nota> notas;

	@OneToMany(mappedBy = "materia", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<DirectorCurso> directorCursos;

	@OneToMany(mappedBy = "materia", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<Asistencia> asistencias;

	@ManyToMany(mappedBy = "materias")
	private Set<Usuario> usuarios = new HashSet<>();

	// ================== CONSTRUCTORES ==================
	public Materia() {
	}

	public Materia(String materia, EstadoMateria estado) {
		this.materia = materia;
		this.estado = estado;
	}

	// ================== GETTERS Y SETTERS ==================

	public Integer getIdMateria() {
		return idMateria;
	}

	public void setIdMateria(Integer idMateria) {
		this.idMateria = idMateria;
	}

	public String getMateria() {
		return materia;
	}

	public void setMateria(String materia) {
		this.materia = materia;
	}

	public EstadoMateria getEstado() {
		return estado;
	}

	public void setEstado(EstadoMateria estado) {
		this.estado = estado;
	}

	public Curso getCurso() {
		return curso;
	}

	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	public List<Nota> getNotas() {
		return notas;
	}

	public void setNotas(List<Nota> notas) {
		this.notas = notas;
	}

	public List<DirectorCurso> getDirectorCursos() {
		return directorCursos;
	}

	public void setDirectorCursos(List<DirectorCurso> directorCursos) {
		this.directorCursos = directorCursos;
	}

	public List<Asistencia> getAsistencias() {
		return asistencias;
	}

	public void setAsistencias(List<Asistencia> asistencias) {
		this.asistencias = asistencias;
	}

	public Set<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(Set<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	// ================== MÉTODOS ==================
	@Override
	public String toString() {
		return "Materia{" + "idMateria=" + idMateria + ", materia='" + materia + '\'' + ", estado=" + estado
				+ ", curso=" + (curso != null ? curso.getNombreDelCurso() : "Sin curso") + '}';
	}
}
