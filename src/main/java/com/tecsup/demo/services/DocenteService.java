package com.tecsup.demo.services;

import com.tecsup.demo.domain.entities.Docente;
import com.tecsup.demo.domain.persistence.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    public List<Docente> getAllDocentes() {
        return docenteRepository.findAll();
    }

    public Optional<Docente> getDocenteById(Long id) {
        return docenteRepository.findById(id);
    }

    public Docente saveDocente(Docente docente) {
        return docenteRepository.save(docente);
    }

    public void deleteDocente(Long id) {
        docenteRepository.deleteById(id);
    }

    public Docente updateDocente(Long id, Docente docenteDetails) {
        Optional<Docente> docente = docenteRepository.findById(id);
        if (docente.isPresent()) {
            Docente docenteExistente = docente.get();
            docenteExistente.setNombre(docenteDetails.getNombre());
            docenteExistente.setEmail(docenteDetails.getEmail());
            docenteExistente.setEspecialidad(docenteDetails.getEspecialidad());
            return docenteRepository.save(docenteExistente);
        }
        return null;
    }

    public List<Docente> searchDocentes(String termino) {
        if (termino == null || termino.isEmpty()) {
            return getAllDocentes();
        }
        List<Docente> resultados = docenteRepository.findByNombreContainingIgnoreCase(termino);
        if (resultados.isEmpty()) {
            resultados = docenteRepository.findByEspecialidadContainingIgnoreCase(termino);
        }
        return resultados;
    }
}
