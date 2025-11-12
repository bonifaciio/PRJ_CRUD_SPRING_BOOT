package com.tecsup.demo.domain.persistence;

import com.tecsup.demo.domain.entities.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    List<Alumno> findByNombreContainingIgnoreCase(String nombre);
    List<Alumno> findByCarreraContainingIgnoreCase(String carrera);
}
