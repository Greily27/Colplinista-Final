package com.sena.colplinista.model;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "roles")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler", "usuarios" })
public class Rol {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idRol;

	private String tipoRol; // Ej: "USER", "ADMIN"

	// ================== RELACIONES ==================
	@OneToMany(mappedBy = "rol")
	@JsonIgnore // ⬅️ evita serialización de esta colección LAZY
	private List<Usuario> usuarios;

	@OneToMany(mappedBy = "rol")
	@JsonIgnore // ⬅️ evita serialización de esta colección LAZY
	private List<Estudiante> estudiantes;

	// ================== CONSTRUCTORES ==================

	// 🚨 SOLUCIÓN: CONSTRUCTOR POR DEFECTO REQUERIDO POR JPA/HIBERNATE
	public Rol() {
	}

	public Rol(int i) {
		// Asumo que 'i' es el idRol
		this.idRol = i;
	}

	public Rol(String tipoRol) {
		this.tipoRol = tipoRol;
	}

	public Rol(Integer idRol, String tipoRol, List<Usuario> usuarios, List<Estudiante> estudiantes) {
		this.idRol = idRol;
		this.tipoRol = tipoRol;
		this.usuarios = usuarios;
		this.estudiantes = estudiantes;
	}

	// ================== GETTERS Y SETTERS ==================

	// ... (El resto de getters, setters y toString son correctos y se mantienen)
	// ...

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

	public List<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public List<Estudiante> getEstudiantes() {
		return estudiantes;
	}

	public void setEstudiantes(List<Estudiante> estudiantes) {
		this.estudiantes = estudiantes;
	}

	// ================== TO STRING ==================
	@Override
	public String toString() {
		return "Rol{" + "idRol=" + idRol + ", tipoRol='" + tipoRol + '\'' + ", cantidadUsuarios="
				+ (usuarios != null ? usuarios.size() : 0) + ", cantidadEstudiantes="
				+ (estudiantes != null ? estudiantes.size() : 0) + '}';
	}
}