package com.sena.colplinista.service;

import com.sena.colplinista.model.Eventos;
import com.sena.colplinista.model.Eventos.Categoria;
import com.sena.colplinista.repository.IEventosRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class EventosServiceImplement implements IEventosService {

	@Autowired
	private IEventosRepository eventosRepository;

	@Override
	public List<Eventos> listar() {
		return eventosRepository.findAll();
	}

	@Override
	public Eventos guardar(Eventos evento) {
		return eventosRepository.save(evento);
	}

	@Override
	public Eventos actualizar(Long id, Eventos ev) {
		Optional<Eventos> optional = eventosRepository.findById(id);
		if (optional.isEmpty())
			throw new RuntimeException("Evento no encontrado");

		Eventos existente = optional.get();

		existente.setTitulo(ev.getTitulo());
		existente.setDescripcion(ev.getDescripcion());
		existente.setLugar(ev.getLugar());
		existente.setFecha(ev.getFecha());
		existente.setCategoria(ev.getCategoria());
		existente.setCategoriaExtra(ev.getCategoriaExtra());

		return eventosRepository.save(existente);
	}

	@Override
	public void eliminar(Long id) {
		eventosRepository.deleteById(id);
	}

	@Override
	public Optional<Eventos> buscarPorId(Long id) {
		return eventosRepository.findById(id);
	}

	@Override
	public List<Eventos> buscarPorCategoria(Categoria categoria) {
		return eventosRepository.findByCategoria(categoria);
	}

	@Override
	public List<Eventos> buscarPorCategoriaExtra(String categoriaExtra) {
		return eventosRepository.findByCategoriaExtraContainingIgnoreCase(categoriaExtra);
	}

	// =====================
	// MULTIMEDIA: Agregar fotos
	// =====================
	@Override
	public Eventos agregarFotos(Long idEvento, List<String> urls) {
		Eventos evento = eventosRepository.findById(idEvento)
				.orElseThrow(() -> new RuntimeException("Evento no encontrado"));

		evento.getFotos().addAll(urls);
		return eventosRepository.save(evento);
	}

	// =====================
	// MULTIMEDIA: Agregar videos
	// =====================
	@Override
	public Eventos agregarVideos(Long idEvento, List<String> urls) {
		Eventos evento = eventosRepository.findById(idEvento)
				.orElseThrow(() -> new RuntimeException("Evento no encontrado"));

		evento.getVideos().addAll(urls);
		return eventosRepository.save(evento);
	}

	// =====================
	// ELIMINAR FOTO POR ÍNDICE
	// =====================
	@Override
	public Eventos eliminarFoto(Long idEvento, int index) {
		Eventos evento = eventosRepository.findById(idEvento)
				.orElseThrow(() -> new RuntimeException("Evento no encontrado"));

		if (index < 0 || index >= evento.getFotos().size()) {
			throw new RuntimeException("Índice de foto inválido");
		}

		evento.getFotos().remove(index);
		return eventosRepository.save(evento);
	}

	// =====================
	// ELIMINAR VIDEO POR ÍNDICE
	// =====================
	@Override
	public Eventos eliminarVideo(Long idEvento, int index) {
		Eventos evento = eventosRepository.findById(idEvento)
				.orElseThrow(() -> new RuntimeException("Evento no encontrado"));

		if (index < 0 || index >= evento.getVideos().size()) {
			throw new RuntimeException("Índice de video inválido");
		}

		evento.getVideos().remove(index);
		return eventosRepository.save(evento);
	}

	public List<Eventos> listarOrdenados() {
		return eventosRepository.findAll().stream().sorted(Comparator.comparing(Eventos::getFecha).reversed()).toList();
	}

	@Override
	public List<Eventos> listarEventos() {
		return eventosRepository.findAll();
	}

}
