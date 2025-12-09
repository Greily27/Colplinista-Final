package com.sena.colplinista.service;

import com.sena.colplinista.model.DirectorCurso;
import java.util.List;
import java.util.Optional;

public interface IDirectorCursoService {

    List<DirectorCurso> findAll();

    Optional<DirectorCurso> findById(Integer id);

    DirectorCurso save(DirectorCurso directorCurso);

    void deleteById(Integer id);

    // Devuelve un solo director de curso por usuario
    DirectorCurso findByUsuarioId(Integer idUsuario);
}
