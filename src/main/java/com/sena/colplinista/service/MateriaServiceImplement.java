package com.sena.colplinista.service;

import com.sena.colplinista.model.Materia;
import com.sena.colplinista.repository.IMateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MateriaServiceImplement implements IMateriaService {

	@Autowired
	private IMateriaRepository materiaRepository;

	@Override
	public List<Materia> findAll() {
		return materiaRepository.findAll();
	}

	@Override
	public List<Materia> findById(Integer id) {
		// Convertir Optional a lista para cumplir la interfaz
		return materiaRepository.findById(id).map(List::of).orElse(List.of());
	}

	@Override
	public Materia save(Materia materia) {
		return materiaRepository.save(materia);
	}

	@Override
	public void deleteById(Integer id) {
		materiaRepository.deleteById(id);
	}

	@Override
	public Materia findByMateria(String materia) {
		return materiaRepository.findByMateria(materia);
	}

	@Override
	public List<Materia> findAllById(List<Integer> materiasId) {
		return materiaRepository.findAllById(materiasId);
	}

	@Override
	public List<Materia> buscarPorId(List<Integer> materiasId) {
		return materiaRepository.findAllById(materiasId);
	}
}
