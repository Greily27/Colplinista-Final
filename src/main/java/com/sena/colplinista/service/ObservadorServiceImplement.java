package com.sena.colplinista.service;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Observador;
import com.sena.colplinista.model.Usuario;
import com.sena.colplinista.repository.IObservadorRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ObservadorServiceImplement implements IObservadorService {

	@Autowired
	private IObservadorRepository observadorRepository;

	@Override
	public List<Observador> findAll() {
		return observadorRepository.findAll();
	}

	@Override
	public Optional<Observador> findById(Integer id) {
		return observadorRepository.findById(id);
	}

	@Override
	public Observador save(Observador observador) {
		return observadorRepository.save(observador);
	}

	@Override
	public void deleteById(Integer id) {
		observadorRepository.deleteById(id);
	}

	@Override
	public List<Observador> findByEstudiante(Estudiante estudiante) {
		return observadorRepository.findByEstudiante(estudiante);
	}

	@Override
	public List<Observador> findByUsuario(Integer usuarioId) {
		return observadorRepository.findByUsuarioIdUsuario(usuarioId);
	}

	@Override
	public List<Observador> findByUsuario(Usuario usuario) {
		return observadorRepository.findByUsuarioIdUsuario(usuario.getIdUsuario());
	}
}
