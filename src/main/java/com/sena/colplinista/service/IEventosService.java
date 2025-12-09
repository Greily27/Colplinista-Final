package com.sena.colplinista.service;

import com.sena.colplinista.model.Eventos;
import com.sena.colplinista.model.Eventos.Categoria;

import java.util.List;
import java.util.Optional;

public interface IEventosService {

	List<Eventos> listar();

	Eventos guardar(Eventos evento);

	Eventos actualizar(Long id, Eventos eventoActualizado);

	void eliminar(Long id);

	Optional<Eventos> buscarPorId(Long id);

	List<Eventos> buscarPorCategoria(Categoria categoria);

	List<Eventos> buscarPorCategoriaExtra(String categoriaExtra);

	// MULTIMEDIA
	Eventos agregarFotos(Long idEvento, List<String> urls);

	Eventos agregarVideos(Long idEvento, List<String> urls);

	Eventos eliminarFoto(Long idEvento, int index);

	Eventos eliminarVideo(Long idEvento, int index);

	List<Eventos> listarOrdenados();

	List<Eventos> listarEventos();
}
