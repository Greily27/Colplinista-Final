package com.sena.colplinista.model;

import jakarta.persistence.*;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@JsonIgnoreProperties({ "estudiantes", "directorCursos", "cursos", "materias" })
@Entity
@Table(name = "usuarios")
public class Usuario {
	public enum EstadoUsuario {
		ACTIVO, INACTIVO
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idUsuario;
	private String documento;
	private String tipoDoc;
	private String apellidos;
	private String nombres;
	private String email;
	private String password;
	private String celular;
	private String especialidad;
	private String direccion;
	private String foto;

	@Enumerated(EnumType.STRING)
	private EstadoUsuario estado = EstadoUsuario.ACTIVO;

	/** ======== RELACIONES ======== */

	@ManyToOne(fetch = FetchType.EAGER) // ✅ EAGER recomendado para roles (se necesita en login)
	@JoinColumn(name = "id_rol")
	private Rol rol;

	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Estudiante> estudiantes;

	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<DirectorCurso> directorCursos;

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "usuario_curso", joinColumns = @JoinColumn(name = "id_usuario"), inverseJoinColumns = @JoinColumn(name = "id_curso"))
	private Set<Curso> cursos = new HashSet<>();

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "usuario_materia", joinColumns = @JoinColumn(name = "id_usuario"), inverseJoinColumns = @JoinColumn(name = "id_materia"))
	private Set<Materia> materias = new HashSet<>();

	/** ======== TRANSIENT ======== */
	@Transient
	private MultipartFile file;

	/** ======== CONSTRUCTORES ======== */
	public Usuario() {
	}

	public Usuario(Integer idUsuario, String documento, String tipoDoc, String apellidos, String nombres, String email,
			String password, String celular, String especialidad, String direccion, String foto, EstadoUsuario estado,
			Rol rol) {
		this.idUsuario = idUsuario;
		this.documento = documento;
		this.tipoDoc = tipoDoc;
		this.apellidos = apellidos;
		this.nombres = nombres;
		this.email = email;
		this.password = password;
		this.celular = celular;
		this.especialidad = especialidad;
		this.direccion = direccion;
		this.foto = foto;
		this.estado = estado;
		this.rol = rol;
	}

	/** ======== GETTERS Y SETTERS ======== */
	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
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

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public EstadoUsuario getEstado() {
		return estado;
	}

	public void setEstado(EstadoUsuario estado) {
		this.estado = estado;
	}

	public Rol getRol() {
		return rol;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}

	public List<Estudiante> getEstudiantes() {
		return estudiantes;
	}

	public void setEstudiantes(List<Estudiante> estudiantes) {
		this.estudiantes = estudiantes;
	}

	public List<DirectorCurso> getDirectorCursos() {
		return directorCursos;
	}

	public void setDirectorCursos(List<DirectorCurso> directorCursos) {
		this.directorCursos = directorCursos;
	}

	public Set<Curso> getCursos() {
		return cursos;
	}

	public void setCursos(Set<Curso> cursos) {
		this.cursos = cursos;
	}

	public Set<Materia> getMaterias() {
		return materias;
	}

	public void setMaterias(Set<Materia> materias) {
		this.materias = materias;
	}

	public MultipartFile getFile() {
		return file;
	}

	public void setFile(MultipartFile file) {
		this.file = file;
	}

	/** ======== MÉTODOS AUXILIARES ======== */
	public boolean esActivo() {
		return this.estado == EstadoUsuario.ACTIVO;
	}

	@Override
	public String toString() {
		return "Usuario{" + "idUsuario=" + idUsuario + ", documento='" + documento + '\'' + ", nombres='" + nombres
				+ '\'' + ", apellidos='" + apellidos + '\'' + ", email='" + email + '\'' + ", estado=" + estado
				+ ", rol=" + (rol != null ? rol.getTipoRol() : "Sin rol") + '}';
	}

	public void setRol(int i) {
		// TODO Auto-generated method stub

	}
}
