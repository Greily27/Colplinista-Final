package com.sena.colplinista.repository;

import com.sena.colplinista.model.Eventos;
import com.sena.colplinista.model.Eventos.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IEventosRepository extends JpaRepository<Eventos, Long> {

	// Buscar por título
	List<Eventos> findByTituloContainingIgnoreCase(String titulo);

	// Buscar por categoría fija
	List<Eventos> findByCategoria(Categoria categoria);

	// Buscar por categoría extra
	List<Eventos> findByCategoriaExtraContainingIgnoreCase(String categoriaExtra);

	// Buscar por título o descripción
	List<Eventos> findByTituloContainingIgnoreCaseOrDescripcionContainingIgnoreCase(String titulo, String descripcion);

}
