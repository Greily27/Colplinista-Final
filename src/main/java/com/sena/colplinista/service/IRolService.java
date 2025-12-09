package com.sena.colplinista.service;

import com.sena.colplinista.model.Rol;
import java.util.List;
import java.util.Optional;

public interface IRolService {

	// Métodos CRUD básicos
	public List<Rol> findAll();

	public Optional<Rol> findById(Integer id);

	public Rol save(Rol rol);

	public void deleteById(Integer id);

	// Método de búsqueda personalizado
	public Rol findByTipoRol(String tipoRol);

	public Rol findByNombres(String string);

}