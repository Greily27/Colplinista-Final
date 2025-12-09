package com.sena.colplinista.service;

import com.sena.colplinista.model.Rol;
import com.sena.colplinista.repository.IRolRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RolServiceImplement implements IRolService {

	@Autowired
	private IRolRepository rolRepository;

	@Override
	public List<Rol> findAll() {
		return rolRepository.findAll();
	}

	@Override
	public Optional<Rol> findById(Integer id) {
		return rolRepository.findById(id);
	}

	@Override
	public Rol save(Rol rol) {
		return rolRepository.save(rol);
	}

	@Override
	public void deleteById(Integer id) {
		rolRepository.deleteById(id);
	}

	@Override
	public Rol findByTipoRol(String tipoRol) {
		return rolRepository.findByTipoRol(tipoRol);
	}

	@Override
	public Rol findByNombres(String string) {
		// TODO Auto-generated method stub
		return null;
	}
}