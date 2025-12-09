package com.sena.colplinista.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "notas")
public class Nota {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idNotas;
	private String periodo;
	private String descripcionNota;
	private Double nota;
	private String desempeño;
	private Integer fallas;
	private String comportamiento;

	// Relaciones
	@ManyToOne
	@JoinColumn(name = "id_materia")
	private Materia materia;

	@ManyToOne
	@JoinColumn(name = "id_usuario")
	private Usuario usuario;

	@ManyToOne
	@JoinColumn(name = "id_estudiante")
	private Estudiante estudiante;

	@ManyToOne
	@JoinColumn(name = "id_curso")
	private Curso curso;

	public Nota() {
	}

	public Nota(String periodo, String descripcionNota, Double nota, String desempeño, Integer fallas,
			String comportamiento) {
		this.periodo = periodo;
		this.descripcionNota = descripcionNota;
		this.nota = nota;
		this.desempeño = desempeño;
		this.fallas = fallas;
		this.comportamiento = comportamiento;
	}

	// Getters y Setters
	public Integer getIdNotas() {
		return idNotas;
	}

	public void setIdNotas(Integer idNotas) {
		this.idNotas = idNotas;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getDescripcionNota() {
		return descripcionNota;
	}

	public void setDescripcionNota(String descripcionNota) {
		this.descripcionNota = descripcionNota;
	}

	public Double getNota() {
		return nota;
	}

	public void setNota(Double nota) {
		this.nota = nota;
	}

	public String getDesempeño() {
		return desempeño;
	}

	public void setDesempeño(String desempeño) {
		this.desempeño = desempeño;
	}

	public Integer getFallas() {
		return fallas;
	}

	public void setFallas(Integer fallas) {
		this.fallas = fallas;
	}

	public String getComportamiento() {
		return comportamiento;
	}

	public void setComportamiento(String comportamiento) {
		this.comportamiento = comportamiento;
	}

	public Materia getMateria() {
		return materia;
	}

	public void setMateria(Materia materia) {
		this.materia = materia;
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

	@Override
	public String toString() {
		return "Nota{" + "idNotas=" + idNotas + ", periodo='" + periodo + '\'' + ", descripcionNota='" + descripcionNota
				+ '\'' + ", nota=" + nota + ", desempeño='" + desempeño + '\'' + ", fallas=" + fallas
				+ ", comportamiento='" + comportamiento + '\'' + '}';
	}
}