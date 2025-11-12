package com.tecsup.demo.services;

import com.tecsup.demo.domain.entities.Curso;
import com.tecsup.demo.domain.persistence.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> getAllCursos() {
        return cursoRepository.findAll();
    }

    public Optional<Curso> getCursoById(Long id) {
        return cursoRepository.findById(id);
    }

    public Curso saveCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    public void deleteCurso(Long id) {
        cursoRepository.deleteById(id);
    }

    public Curso updateCurso(Long id, Curso cursoDetails) {
        Optional<Curso> curso = cursoRepository.findById(id);
        if (curso.isPresent()) {
            Curso cursoExistente = curso.get();
            cursoExistente.setNombre(cursoDetails.getNombre());
            cursoExistente.setCreditos(cursoDetails.getCreditos());
            return cursoRepository.save(cursoExistente);
        }
        return null;
    }

    public List<Curso> searchCursos(String termino) {
        if (termino == null || termino.isEmpty()) {
            return getAllCursos();
        }
        return cursoRepository.findByNombreContainingIgnoreCase(termino);
    }
}
