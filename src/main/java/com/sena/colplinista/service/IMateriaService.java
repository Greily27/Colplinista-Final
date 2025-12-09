package com.sena.colplinista.service;

import com.sena.colplinista.model.Materia;
import java.util.List;

public interface IMateriaService {

	// Métodos CRUD básicos
	public List<Materia> findAll();

	public List<Materia> findById(Integer id);

	public Materia save(Materia materia);

	public void deleteById(Integer id);

	// Método de búsqueda personalizado
	public Materia findByMateria(String materia);

	public List<Materia> findAllById(List<Integer> materiasId);

	public List<Materia> buscarPorId(List<Integer> materiasId);

}