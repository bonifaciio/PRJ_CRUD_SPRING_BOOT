package com.tecsup.demo.domain.persistence;

import com.tecsup.demo.domain.entities.Auditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditoriaRepository extends JpaRepository<Auditoria, Long> {
    List<Auditoria> findByEntidad(String entidad);
    List<Auditoria> findByOperacion(String operacion);
    List<Auditoria> findByIdRecurso(Long idRecurso);
}
