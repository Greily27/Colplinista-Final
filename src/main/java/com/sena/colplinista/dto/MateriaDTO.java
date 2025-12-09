package com.sena.colplinista.dto;

public class MateriaDTO {

	private Integer idMateria;
	private String materia;

	public MateriaDTO() {
	}

	public MateriaDTO(Integer idMateria, String materia) {
		this.idMateria = idMateria;
		this.materia = materia;
	}

	public MateriaDTO(com.sena.colplinista.model.Materia m) {
		this.idMateria = m.getIdMateria();
		this.materia = m.getMateria();
	}

	public Integer getIdMateria() {
		return idMateria;
	}

	public void setIdMateria(Integer idMateria) {
		this.idMateria = idMateria;
	}

	public String getMateria() {
		return materia;
	}

	public void setMateria(String materia) {
		this.materia = materia;
	}
}
