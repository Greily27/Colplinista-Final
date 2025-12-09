package com.sena.colplinista.service;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Observador;
import com.sena.colplinista.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface IObservadorService {

	// Métodos CRUD básicos
	public List<Observador> findAll();

	public Optional<Observador> findById(Integer id);

	public Observador save(Observador observador);

	public void deleteById(Integer id);

	// Métodos de búsqueda personalizada
	public List<Observador> findByEstudiante(Estudiante estudiante);

	public List<Observador> findByUsuario(Usuario usuario);

	List<Observador> findByUsuario(Integer usuario);

}