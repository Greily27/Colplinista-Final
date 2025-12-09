package com.sena.colplinista.service;

import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Materia;
import com.sena.colplinista.model.Nota;
import com.sena.colplinista.repository.INotaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotaServiceImplement implements INotaService {

	@Autowired
	private INotaRepository notaRepository;

	@Override
	public List<Nota> findAll() {
		return notaRepository.findAll();
	}

	@Override
	public Optional<Nota> findById(Integer id) {
		return notaRepository.findById(id);
	}

	@Override
	public Nota save(Nota nota) {
		return notaRepository.save(nota);
	}

	@Override
	public void deleteById(Integer id) {
		notaRepository.deleteById(id);
	}

	@Override
	public List<Nota> findByEstudiante(Estudiante estudiante) {
		return notaRepository.findByEstudiante(estudiante);
	}

	@Override
	public List<Nota> findByMateria(Materia materia) {
		return notaRepository.findByMateria(materia);
	}

	@Override
	public List<Nota> findByPeriodo(String periodo) {
		return notaRepository.findByPeriodo(periodo);
	}

	@Override
	public List<Nota> findByEstudianteAndMateria(Estudiante estudiante, Materia materia) {
		return notaRepository.findByEstudianteAndMateria(estudiante, materia);
	}
}