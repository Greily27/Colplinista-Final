package com.sena.colplinista.model;

import jakarta.persistence.*;
import java.time.Year;
import java.util.List;

@Entity
@Table(name = "directores_cursos")
public class DirectorCurso {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idDirectorCurso;

	private Year year;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_usuario")
	private Usuario usuario; // ✅ el docente/director

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_curso")
	private Curso curso;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_materia")
	private Materia materia;

	@OneToMany(mappedBy = "directorCurso", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Estudiante> estudiantes;

	public DirectorCurso() {
	}

	public DirectorCurso(Year year) {
		this.year = year;
	}

	// Getters y Setters
	public Integer getIdDirectorCurso() {
		return idDirectorCurso;
	}

	public void setIdDirectorCurso(Integer idDirectorCurso) {
		this.idDirectorCurso = idDirectorCurso;
	}

	public Year getYear() {
		return year;
	}

	public void setYear(Year year) {
		this.year = year;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Curso getCurso() {
		return curso;
	}

	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	public Materia getMateria() {
		return materia;
	}

	public void setMateria(Materia materia) {
		this.materia = materia;
	}

	public List<Estudiante> getEstudiantes() {
		return estudiantes;
	}

	public void setEstudiantes(List<Estudiante> estudiantes) {
		this.estudiantes = estudiantes;
	}

	@Override
	public String toString() {
		return "DirectorCurso{" + "idDirectorCurso=" + idDirectorCurso + ", year=" + year + ", usuario="
				+ (usuario != null ? usuario.getNombres() : "null") + ", materia="
				+ (materia != null ? materia.getMateria() : "null") + '}';
	}

	public String getNombres() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getApellidos() {
		// TODO Auto-generated method stub
		return null;
	}
}
