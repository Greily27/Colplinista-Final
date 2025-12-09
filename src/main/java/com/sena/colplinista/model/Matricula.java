package com.sena.colplinista.model;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "matriculas")
public class Matricula {

	public enum EstadoSeguro {
		PAGO, PENDIENTE, CANCELADO
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idMatricula;

	private Integer yearAcademic;

	@Temporal(TemporalType.DATE)
	private Date fechaMatricula;

	@Enumerated(EnumType.STRING)
	private EstadoSeguro estadoSeguro = EstadoSeguro.PENDIENTE;

	@Column(name = "referencia_pago", unique = true)
	private String referenciaPago;

	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaPagoSeguro;

	@Column(columnDefinition = "TEXT")
	private String observaciones;

	@ElementCollection
	@CollectionTable(name = "matricula_documentos", joinColumns = @JoinColumn(name = "id_matricula"))
	@Column(name = "url_documento")
	@JsonIgnore
	private List<String> documentos;

	@ManyToOne
	@JoinColumn(name = "id_curso", nullable = false)
	private Curso curso;

	@ManyToOne
	@JoinColumn(name = "id_estudiante", nullable = false)
	private Estudiante estudiante;

	// ========= CAMPOS DEL FORMULARIO (NO BD) =========
	@Transient
	private String nombreTutor;

	@Transient
	private String documentoTutor;

	@Transient
	private String telefonoTutor;

	@Transient
	private String emailTutor;

	@Transient
	private String ocupacionTutor;

	@Transient
	private List<MultipartFile> archivosSubidos;

	// ========= GETTERS & SETTERS =========

	public Integer getIdMatricula() {
		return idMatricula;
	}

	public void setIdMatricula(Integer idMatricula) {
		this.idMatricula = idMatricula;
	}

	public Integer getYearAcademic() {
		return yearAcademic;
	}

	public void setYearAcademic(Integer yearAcademic) {
		this.yearAcademic = yearAcademic;
	}

	public Date getFechaMatricula() {
		return fechaMatricula;
	}

	public void setFechaMatricula(Date fechaMatricula) {
		this.fechaMatricula = fechaMatricula;
	}

	public EstadoSeguro getEstadoSeguro() {
		return estadoSeguro;
	}

	public void setEstadoSeguro(EstadoSeguro estadoSeguro) {
		this.estadoSeguro = estadoSeguro;
	}

	public String getReferenciaPago() {
		return referenciaPago;
	}

	public void setReferenciaPago(String referenciaPago) {
		this.referenciaPago = referenciaPago;
	}

	public Date getFechaPagoSeguro() {
		return fechaPagoSeguro;
	}

	public void setFechaPagoSeguro(Date fechaPagoSeguro) {
		this.fechaPagoSeguro = fechaPagoSeguro;
	}

	public List<String> getDocumentos() {
		return documentos;
	}

	public void setDocumentos(List<String> documentos) {
		this.documentos = documentos;
	}

	public Curso getCurso() {
		return curso;
	}

	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	public Estudiante getEstudiante() {
		return estudiante;
	}

	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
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

	public List<MultipartFile> getArchivosSubidos() {
		return archivosSubidos;
	}

	public void setArchivosSubidos(List<MultipartFile> archivosSubidos) {
		this.archivosSubidos = archivosSubidos;
	}

	@Override
	public String toString() {
		return "Matricula{" + "idMatricula=" + idMatricula + ", yearAcademic=" + yearAcademic + ", fechaMatricula="
				+ fechaMatricula + ", estadoSeguro=" + estadoSeguro + ", curso="
				+ (curso != null ? curso.getNombreDelCurso() : "null") + ", estudiante="
				+ (estudiante != null ? estudiante.getNombres() : "null") + '}';
	}
}
