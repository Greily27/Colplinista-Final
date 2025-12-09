package com.sena.colplinista.repository;

import com.sena.colplinista.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IRolRepository extends JpaRepository<Rol, Integer> {
    
    // Busca un rol por su tipo de rol (ej. "Administrador")
    Rol findByTipoRol(String tipoRol);
    
}