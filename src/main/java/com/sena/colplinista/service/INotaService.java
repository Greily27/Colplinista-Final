package com.sena.colplinista.service;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Materia;
import com.sena.colplinista.model.Nota;
import java.util.List;
import java.util.Optional;

public interface INotaService {

	// Métodos CRUD básicos
	public List<Nota> findAll();

	public Optional<Nota> findById(Integer id);

	public Nota save(Nota nota);

	public void deleteById(Integer id);

	// Métodos de búsqueda personalizada
	public List<Nota> findByEstudiante(Estudiante estudiante);

	public List<Nota> findByMateria(Materia materia);

	public List<Nota> findByPeriodo(String periodo);

	public List<Nota> findByEstudianteAndMateria(Estudiante estudiante, Materia materia);

}