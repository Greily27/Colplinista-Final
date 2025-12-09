package com.sena.colplinista.service;

import com.sena.colplinista.model.DirectorCurso;
import com.sena.colplinista.repository.IDirectorCursoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DirectorCursoServiceImplement implements IDirectorCursoService {

    @Autowired
    private IDirectorCursoRepository directorCursoRepository;

    @Override
    public List<DirectorCurso> findAll() {
        return directorCursoRepository.findAll();
    }

    @Override
    public Optional<DirectorCurso> findById(Integer id) {
        return directorCursoRepository.findById(id);
    }

    @Override
    public DirectorCurso save(DirectorCurso directorCurso) {
        return directorCursoRepository.save(directorCurso);
    }

    @Override
    public void deleteById(Integer id) {
        directorCursoRepository.deleteById(id);
    }

    @Override
    public DirectorCurso findByUsuarioId(Integer idUsuario) {
        return directorCursoRepository.findByUsuario_IdUsuario(idUsuario);
    }
}
