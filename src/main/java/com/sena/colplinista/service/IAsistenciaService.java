package com.sena.colplinista.service;

import com.sena.colplinista.model.Asistencia;
import java.util.List;
import java.util.Optional;

public interface IAsistenciaService {

	public List<Asistencia> findAll();

	public Optional<Asistencia> findById(Integer id);

	public Asistencia save(Asistencia asistencia);

	public void deleteById(Integer id);

}