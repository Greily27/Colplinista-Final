package com.sena.colplinista.dto;

import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.Materia;
import com.sena.colplinista.model.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO (Data Transfer Object) para enviar solo los datos necesarios de la
 * entidad Usuario al frontend (por ejemplo, al modal de edición).
 */
public class UsuarioDTO {

	private Integer idUsuario;
	private String nombres;
	private String apellidos;
	private String tipoDoc;
	private String documento;
	private String email;
	private String direccion;
	private String celular;
	private String estado;
	private String rol;
	private String foto; // opcional si deseas mostrar la imagen actual

	// 🔹 Nuevos campos para cursos y materias
	private List<Integer> cursoIds = new ArrayList<>();
	private List<String> cursoNombres = new ArrayList<>();

	private List<Integer> materiaIds = new ArrayList<>();
	private List<String> materiaNombres = new ArrayList<>();

	// 🔹 Constructor vacío
	public UsuarioDTO() {
	}

	// 🔹 Constructor que recibe un Usuario y mapea sus campos
	public UsuarioDTO(Usuario u) {
		this.idUsuario = u.getIdUsuario();
		this.nombres = u.getNombres();
		this.apellidos = u.getApellidos();
		this.tipoDoc = u.getTipoDoc();
		this.documento = u.getDocumento();
		this.email = u.getEmail();
		this.direccion = u.getDireccion();
		this.celular = u.getCelular();
		this.estado = (u.getEstado() != null) ? u.getEstado().name() : null;
		this.rol = (u.getRol() != null) ? u.getRol().getTipoRol() : null;
		this.foto = u.getFoto();

		// Mapear cursos
		if (u.getCursos() != null) {
			this.cursoIds = u.getCursos().stream().map(Curso::getIdCurso).collect(Collectors.toList());
			this.cursoNombres = u.getCursos().stream().map(Curso::getNombreDelCurso).collect(Collectors.toList());
		}

		// Mapear materias
		if (u.getMaterias() != null) {
			this.materiaIds = u.getMaterias().stream().map(Materia::getIdMateria).collect(Collectors.toList());
			this.materiaNombres = u.getMaterias().stream().map(Materia::getMateria).collect(Collectors.toList());
		}
	}

	// ====== GETTERS & SETTERS ======
	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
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

	public String getTipoDoc() {
		return tipoDoc;
	}

	public void setTipoDoc(String tipoDoc) {
		this.tipoDoc = tipoDoc;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getRol() {
		return rol;
	}

	public void setRol(String rol) {
		this.rol = rol;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public List<Integer> getCursoIds() {
		return cursoIds;
	}

	public void setCursoIds(List<Integer> cursoIds) {
		this.cursoIds = cursoIds;
	}

	public List<String> getCursoNombres() {
		return cursoNombres;
	}

	public void setCursoNombres(List<String> cursoNombres) {
		this.cursoNombres = cursoNombres;
	}

	public List<Integer> getMateriaIds() {
		return materiaIds;
	}

	public void setMateriaIds(List<Integer> materiaIds) {
		this.materiaIds = materiaIds;
	}

	public List<String> getMateriaNombres() {
		return materiaNombres;
	}

	public void setMateriaNombres(List<String> materiaNombres) {
		this.materiaNombres = materiaNombres;
	}

	@Override
	public String toString() {
		return "UsuarioDTO{" + "idUsuario=" + idUsuario + ", nombres='" + nombres + '\'' + ", apellidos='" + apellidos
				+ '\'' + ", tipoDoc='" + tipoDoc + '\'' + ", documento='" + documento + '\'' + ", email='" + email
				+ '\'' + ", direccion='" + direccion + '\'' + ", celular='" + celular + '\'' + ", estado='" + estado
				+ '\'' + ", rol='" + rol + '\'' + ", foto='" + foto + '\'' + ", cursoIds=" + cursoIds
				+ ", cursoNombres=" + cursoNombres + ", materiaIds=" + materiaIds + ", materiaNombres=" + materiaNombres
				+ '}';
	}
}
