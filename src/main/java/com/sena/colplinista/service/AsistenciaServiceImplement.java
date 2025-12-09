package com.sena.colplinista.service;

import com.sena.colplinista.model.Asistencia;
import com.sena.colplinista.repository.IAsistenciaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AsistenciaServiceImplement implements IAsistenciaService {

	@Autowired
	private IAsistenciaRepository asistenciaRepository;

	@Override
	public List<Asistencia> findAll() {
		return asistenciaRepository.findAll();
	}

	@Override
	public Optional<Asistencia> findById(Integer id) {
		return asistenciaRepository.findById(id);
	}

	@Override
	public Asistencia save(Asistencia asistencia) {
		return asistenciaRepository.save(asistencia);
	}

	@Override
	public void deleteById(Integer id) {
		asistenciaRepository.deleteById(id);
	}
}