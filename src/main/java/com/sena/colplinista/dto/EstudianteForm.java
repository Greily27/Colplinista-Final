package com.sena.colplinista.dto;

import java.time.Year;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.Curso.EstadoCurso;
import com.sena.colplinista.model.DirectorCurso;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Rol;

public class EstudianteForm {

	// =================== DATOS BÁSICOS ===================
	private Integer idEstudiante;
	private String nombres;
	private String apellidos;
	private String documento;

	private String email;

	@JsonProperty("email")
	public String getEmail() {
		return email;
	}

	@JsonProperty("email")
	public void setEmail(String email) {
		this.email = email;
	}

	private String estado;
	private String foto;

	// =================== CAMPOS NUEVOS ===================
	private String tipoDoc;
	private String celular;
	private String direccion;

	// =================== ROL ===================
	private Integer idRol;
	private String tipoRol;

	// =================== CURSO ===================
	private Integer idCurso;
	private String nombreCurso;
	private EstadoCurso estadoCurso;

	// =================== DIRECTOR ===================
	private Integer idDirectorCurso;
	private Year year;
	private Integer directorCurso;

	// =================== CONSTRUCTOR VACÍO ===================
	public EstudianteForm() {
	}

	// =================== CONSTRUCTOR DESDE ENTITY ===================
	public EstudianteForm(Estudiante e) {
		this.idEstudiante = e.getIdEstudiante();
		this.nombres = e.getNombres();
		this.apellidos = e.getApellidos();
		this.documento = e.getDocumento();
		this.email = e.getEmail();
		this.estado = (e.getEstado() != null) ? e.getEstado().name() : null;
		this.foto = e.getFoto();

		Rol rol = e.getRol();
		if (rol != null) {
			this.idRol = rol.getIdRol();
			this.tipoRol = rol.getTipoRol();
		}

		Curso curso = e.getCurso();
		if (curso != null) {
			this.idCurso = curso.getIdCurso();
			this.nombreCurso = curso.getNombreDelCurso();
			this.estadoCurso = curso.getEstado();
		}

		DirectorCurso dc = e.getDirectorCurso();
		if (dc != null) {
			this.idDirectorCurso = dc.getIdDirectorCurso();
			this.year = dc.getYear();
			this.directorCurso = dc.getIdDirectorCurso();
		}
	}

	// =================== GETTERS & SETTERS ===================

	public Integer getIdEstudiante() {
		return idEstudiante;
	}

	public void setIdEstudiante(Integer idEstudiante) {
		this.idEstudiante = idEstudiante;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public String getTipoDoc() {
		return tipoDoc;
	}

	public void setTipoDoc(String tipoDoc) {
		this.tipoDoc = tipoDoc;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Integer getIdRol() {
		return idRol;
	}

	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}

	public String getTipoRol() {
		return tipoRol;
	}

	public void setTipoRol(String tipoRol) {
		this.tipoRol = tipoRol;
	}

	public Integer getIdCurso() {
		return idCurso;
	}

	public void setIdCurso(Integer idCurso) {
		this.idCurso = idCurso;
	}

	public String getNombreCurso() {
		return nombreCurso;
	}

	public void setNombreCurso(String nombreCurso) {
		this.nombreCurso = nombreCurso;
	}

	public EstadoCurso getEstadoCurso() {
		return estadoCurso;
	}

	public void setEstadoCurso(EstadoCurso estadoCurso) {
		this.estadoCurso = estadoCurso;
	}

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

	public Integer getDirectorCurso() {
		return directorCurso;
	}

	public void setDirectorCurso(Integer directorCurso) {
		this.directorCurso = directorCurso;
	}

	@Override
	public String toString() {
		return "EstudianteForm [idEstudiante=" + idEstudiante + ", nombres=" + nombres + ", apellidos=" + apellidos
				+ ", documento=" + documento + ", email=" + email + ", estado=" + estado + ", foto=" + foto
				+ ", tipoDoc=" + tipoDoc + ", celular=" + celular + ", direccion=" + direccion + ", idRol=" + idRol
				+ ", tipoRol=" + tipoRol + ", idCurso=" + idCurso + ", nombreCurso=" + nombreCurso + ", estadoCurso="
				+ estadoCurso + ", idDirectorCurso=" + idDirectorCurso + ", year=" + year + ", directorCurso="
				+ directorCurso + "]";
	}
}
