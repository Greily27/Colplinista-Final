package com.sena.colplinista.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "asistencias")
public class Asistencia {

	public enum TipoAsistencia {
		ASISTE, NO_ASISTE, JUSTIFICADO
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idAsistencia;

	private TipoAsistencia tipoAsistencia;

	private Date fecha;

	// Relaciones
	@ManyToOne
	@JoinColumn(name = "id_materia")
	private Materia materia;

	@ManyToOne
	@JoinColumn(name = "id_estudiante")
	private Estudiante estudiante;

	public Asistencia() {
	}

	public Asistencia(TipoAsistencia tipoAsistencia, Date fecha) {
		this.tipoAsistencia = tipoAsistencia;
		this.fecha = fecha;
	}

	// Getters y Setters
	public Integer getIdAsistencia() {
		return idAsistencia;
	}

	public void setIdAsistencia(Integer idAsistencia) {
		this.idAsistencia = idAsistencia;
	}

	public TipoAsistencia getTipoAsistencia() {
		return tipoAsistencia;
	}

	public void setTipoAsistencia(TipoAsistencia tipoAsistencia) {
		this.tipoAsistencia = tipoAsistencia;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Materia getMateria() {
		return materia;
	}

	public void setMateria(Materia materia) {
		this.materia = materia;
	}

	public Estudiante getEstudiante() {
		return estudiante;
	}

	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}

	@Override
	public String toString() {
		return "Asistencia{" + "idAsistencia=" + idAsistencia + ", tipoAsistencia=" + tipoAsistencia + ", fecha="
				+ fecha + '}';
	}
}