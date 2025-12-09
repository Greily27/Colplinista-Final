package com.sena.colplinista.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "cursos")
public class Curso {

	public enum EstadoCurso {
		ACTIVO, INACTIVO
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idCurso;

	private String nombreDelCurso;

	@Enumerated(EnumType.STRING)
	private EstadoCurso estado;

	// ================== RELACIÓN CORRECTA CON MATERIA ==================
	// 🔥 MUY IMPORTANTE: Un curso tiene muchas materias
	@OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Materia> materias = new ArrayList<>();

	// ================== RESTO DE RELACIONES ==================

	@OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Nota> notas = new ArrayList<>();

	@OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<DirectorCurso> directorCursos = new ArrayList<>();

	@OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Observador> observadores = new ArrayList<>();

	@ManyToMany(mappedBy = "cursos")
	private Set<Usuario> usuarios = new HashSet<>();

	@OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Estudiante> estudiantes = new ArrayList<>();

	@OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Matricula> matriculas = new ArrayList<>();

	// ================== CONSTRUCTORES ==================

	public Curso() {
	}

	public Curso(String nombreDelCurso, EstadoCurso estado) {
		this.nombreDelCurso = nombreDelCurso;
		this.estado = estado;
	}

	// ================== GETTERS Y SETTERS ==================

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

	public EstadoCurso getEstado() {
		return estado;
	}

	public void setEstado(EstadoCurso estado) {
		this.estado = estado;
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

	public List<Observador> getObservadores() {
		return observadores;
	}

	public void setObservadores(List<Observador> observadores) {
		this.observadores = observadores;
	}

	public Set<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(Set<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public List<Estudiante> getEstudiantes() {
		return estudiantes;
	}

	public void setEstudiantes(List<Estudiante> estudiantes) {
		this.estudiantes = estudiantes;
	}

	public List<Matricula> getMatriculas() {
		return matriculas;
	}

	public void setMatriculas(List<Matricula> matriculas) {
		this.matriculas = matriculas;
	}

	public List<Materia> getMaterias() {
		return materias;
	}

	public void setMaterias(List<Materia> materias) {
		this.materias = materias;
	}

	@Override
	public String toString() {
		return "Curso{" + "idCurso=" + idCurso + ", nombreDelCurso='" + nombreDelCurso + '\'' + ", estado=" + estado
				+ '}';
	}
}
