package com.sena.colplinista.repository;

import com.sena.colplinista.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMateriaRepository extends JpaRepository<Materia, Integer> {

	// Busca una materia por su nombre
	Materia findByMateria(String materia);

}
