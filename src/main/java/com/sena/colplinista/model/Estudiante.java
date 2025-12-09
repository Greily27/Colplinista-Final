package com.sena.colplinista.model;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

	public enum EstadoEstudiante {
		ACTIVO, INACTIVO
	}

	@Id
	@Column(name = "idEstudiante")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idEstudiante;

	// Datos Personales
	private String documento;
	private String tipoDoc;
	private String apellidos;
	private String nombres;
	private String email;
	private String celular;
	private String direccion;
	private String password;
	private String foto;

	// Datos Académicos
	private Double promedio;
	private String mensaje;

	// Datos del Tutor
	private String nombreTutor;
	private String documentoTutor;
	private String telefonoTutor;
	private String emailTutor;
	private String ocupacionTutor;

	@Enumerated(EnumType.STRING)
	private EstadoEstudiante estado; // Usar el Enum nativo

	// =============================
	// RELACIONES JPA
	// =============================

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_curso", nullable = true)
	@JsonIgnoreProperties({ "estudiantes", "usuarios" })
	private Curso curso;

	// NOTA: El rol del Estudiante está mejor asociado a la entidad Usuario.
	// Si lo mantienes aquí, asegúrate que haya sincronización.
	@ManyToOne
	@JoinColumn(name = "id_rol")
	@JsonIgnoreProperties({ "usuarios", "estudiantes" })
	private Rol rol;

	@ManyToOne
	@JoinColumn(name = "id_usuario")
	@JsonIgnoreProperties({ "cursos", "materias", "rol" })
	private Usuario usuario;

	@ManyToOne
	@JoinColumn(name = "id_director_curso")
	private DirectorCurso directorCurso;

	@OneToMany(mappedBy = "estudiante")
	private List<Asistencia> asistencias;

	@OneToMany(mappedBy = "estudiante")
	private List<Observador> observadores;

	@OneToMany(mappedBy = "estudiante")
	private List<Nota> notas;

	@OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL)
	private List<Matricula> matriculas;

	// =============================
	// CONSTRUCTORES
	// =============================

	public Estudiante() {
	}

	// Constructor con todos los campos (Mantenido para compatibilidad)
	public Estudiante(Integer idEstudiante, String documento, String tipoDoc, String apellidos, String nombres,
			String email, String celular, String direccion, Double promedio, String mensaje, String password,
			String foto, String nombreTutor, String documentoTutor, String telefonoTutor, String emailTutor,
			String ocupacionTutor, EstadoEstudiante estado, Curso curso, Rol rol, Usuario usuario,
			DirectorCurso directorCurso, List<Asistencia> asistencias, List<Observador> observadores, List<Nota> notas,
			List<Matricula> matriculas) {

		this.idEstudiante = idEstudiante;
		this.documento = documento;
		this.tipoDoc = tipoDoc;
		this.apellidos = apellidos;
		this.nombres = nombres;
		this.email = email;
		this.celular = celular;
		this.direccion = direccion;
		this.promedio = promedio;
		this.mensaje = mensaje;
		this.password = password;
		this.foto = foto;
		this.nombreTutor = nombreTutor;
		this.documentoTutor = documentoTutor;
		this.telefonoTutor = telefonoTutor;
		this.emailTutor = emailTutor;
		this.ocupacionTutor = ocupacionTutor;
		this.estado = estado;
		this.curso = curso;
		this.rol = rol;
		this.usuario = usuario;
		this.directorCurso = directorCurso;
		this.asistencias = asistencias;
		this.observadores = observadores;
		this.notas = notas;
		this.matriculas = matriculas;
	}

	// =============================
	// GETTERS & SETTERS
	// =============================

	// ... [Todos los Getters y Setters de las propiedades simples son correctos y
	// se mantienen] ...

	public Integer getIdEstudiante() {
		return idEstudiante;
	}

	public void setIdEstudiante(Integer idEstudiante) {
		this.idEstudiante = idEstudiante;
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

	public Double getPromedio() {
		return promedio;
	}

	public void setPromedio(Double promedio) {
		this.promedio = promedio;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public String getNombreTutor() {
		return nombreTutor;
	}

	public void setNombreTutor(String nombreTutor) {
		this.nombreTutor = nombreTutor;
	}

	public String getDocumentoTutor() {
		return documentoTutor;
	}

	public void setDocumentoTutor(String documentoTutor) {
		this.documentoTutor = documentoTutor;
	}

	public String getTelefonoTutor() {
		return telefonoTutor;
	}

	public void setTelefonoTutor(String telefonoTutor) {
		this.telefonoTutor = telefonoTutor;
	}

	public String getEmailTutor() {
		return emailTutor;
	}

	public void setEmailTutor(String emailTutor) {
		this.emailTutor = emailTutor;
	}

	public String getOcupacionTutor() {
		return ocupacionTutor;
	}

	public void setOcupacionTutor(String ocupacionTutor) {
		this.ocupacionTutor = ocupacionTutor;
	}

	// === Setters para Estado (Enum y String) ===

	public EstadoEstudiante getEstado() {
		return estado;
	}

	// Setter para el Enum (preferido por JPA)
	public void setEstado(EstadoEstudiante estado) {
		this.estado = estado;
	}

	// 🚨 Setter para recibir String (SOLUCIÓN al problema del controlador)
	// Esto permite que el controlador use: estudiante.setEstado("ACTIVO");
	public void setEstado(String estadoString) {
		try {
			// Convierte el String a mayúsculas para que coincida con el Enum
			this.estado = EstadoEstudiante.valueOf(estadoString.toUpperCase());
		} catch (IllegalArgumentException e) {
			// Manejar el caso si el String no coincide con ACTIVO o INACTIVO
			System.err.println("Advertencia: Valor de estado de estudiante inválido: " + estadoString);
		}
	}

	// === Getters y Setters para Relaciones ===

	public Curso getCurso() {
		return curso;
	}

	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	public Rol getRol() {
		return rol;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public DirectorCurso getDirectorCurso() {
		return directorCurso;
	}

	public void setDirectorCurso(DirectorCurso directorCurso) {
		this.directorCurso = directorCurso;
	}

	public List<Asistencia> getAsistencias() {
		return asistencias;
	}

	public void setAsistencias(List<Asistencia> asistencias) {
		this.asistencias = asistencias;
	}

	public List<Observador> getObservadores() {
		return observadores;
	}

	public void setObservadores(List<Observador> observadores) {
		this.observadores = observadores;
	}

	public List<Nota> getNotas() {
		return notas;
	}

	public void setNotas(List<Nota> notas) {
		this.notas = notas;
	}

	public List<Matricula> getMatriculas() {
		return matriculas;
	}

	public void setMatriculas(List<Matricula> matriculas) {
		this.matriculas = matriculas;
	}

	// =============================
	// TO STRING
	// =============================

	@Override
	public String toString() {
		return "Estudiante{" + "idEstudiante=" + idEstudiante + ", documento='" + documento + '\'' + ", tipoDoc='"
				+ tipoDoc + '\'' + ", apellidos='" + apellidos + '\'' + ", nombres='" + nombres + '\'' + ", email='"
				+ email + '\'' + ", celular='" + celular + '\'' + ", direccion='" + direccion + '\'' + ", promedio="
				+ promedio + ", mensaje='" + mensaje + '\'' + ", nombreTutor='" + nombreTutor + '\''
				+ ", documentoTutor='" + documentoTutor + '\'' + ", telefonoTutor='" + telefonoTutor + '\''
				+ ", emailTutor='" + emailTutor + '\'' + ", ocupacionTutor='" + ocupacionTutor + '\'' + ", estado="
				+ estado + ", curso=" + (curso != null ? curso.getIdCurso() : "null") + ", rol="
				+ (rol != null ? rol.getIdRol() : "null") + ", usuario="
				+ (usuario != null ? usuario.getIdUsuario() : "null") + '}';
	}
}