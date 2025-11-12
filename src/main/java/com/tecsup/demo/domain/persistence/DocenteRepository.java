package com.tecsup.demo.domain.persistence;

import com.tecsup.demo.domain.entities.Docente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DocenteRepository extends JpaRepository<Docente, Long> {
    List<Docente> findByNombreContainingIgnoreCase(String nombre);
    List<Docente> findByEspecialidadContainingIgnoreCase(String especialidad);
}
