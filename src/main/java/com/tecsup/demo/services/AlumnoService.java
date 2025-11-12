package com.tecsup.demo.services;

import com.tecsup.demo.domain.entities.Alumno;
import com.tecsup.demo.domain.persistence.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AlumnoService {

    @Autowired
    private AlumnoRepository alumnoRepository;

    public List<Alumno> getAllAlumnos() {
        return alumnoRepository.findAll();
    }

    public Optional<Alumno> getAlumnoById(Long id) {
        return alumnoRepository.findById(id);
    }

    public Alumno saveAlumno(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    public void deleteAlumno(Long id) {
        alumnoRepository.deleteById(id);
    }

    public Alumno updateAlumno(Long id, Alumno alumnoDetails) {
        Optional<Alumno> alumno = alumnoRepository.findById(id);
        if (alumno.isPresent()) {
            Alumno alumnoExistente = alumno.get();
            alumnoExistente.setNombre(alumnoDetails.getNombre());
            alumnoExistente.setEmail(alumnoDetails.getEmail());
            alumnoExistente.setCarrera(alumnoDetails.getCarrera());
            return alumnoRepository.save(alumnoExistente);
        }
        return null;
    }

    public List<Alumno> searchAlumnos(String termino) {
        if (termino == null || termino.isEmpty()) {
            return getAllAlumnos();
        }
        List<Alumno> resultados = alumnoRepository.findByNombreContainingIgnoreCase(termino);
        if (resultados.isEmpty()) {
            resultados = alumnoRepository.findByCarreraContainingIgnoreCase(termino);
        }
        return resultados;
    }
}
