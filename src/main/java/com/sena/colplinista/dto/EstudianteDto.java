package com.sena.colplinista.dto;

public class EstudianteDto {

	// ID del usuario logueado (rol 5 - USER)
	private Integer usuarioId;

	// Datos del estudiante
	private String nombres;
	private String apellidos;
	private String documento;
	private String tipoDoc;
	private String email;
	private String celular;
	private String direccion;

	// Curso al que se va a matricular
	private Integer cursoId;

	// 🔹 Constructor vacío
	public EstudianteDto() {
	}

	// 🔹 Constructor completo (opcional)
	public EstudianteDto(Integer usuarioId, String nombres, String apellidos, String documento, String tipoDoc,
			String email, String celular, String direccion, Integer cursoId) {
		this.usuarioId = usuarioId;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.documento = documento;
		this.tipoDoc = tipoDoc;
		this.email = email;
		this.celular = celular;
		this.direccion = direccion;
		this.cursoId = cursoId;
	}

	// ============= GETTERS & SETTERS =============

	public Integer getUsuarioId() {
		return usuarioId;
	}

	public void setUsuarioId(Integer usuarioId) {
		this.usuarioId = usuarioId;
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

	public String getTipoDoc() {
		return tipoDoc;
	}

	public void setTipoDoc(String tipoDoc) {
		this.tipoDoc = tipoDoc;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public Integer getCursoId() {
		return cursoId;
	}

	public void setCursoId(Integer cursoId) {
		this.cursoId = cursoId;
	}
}
