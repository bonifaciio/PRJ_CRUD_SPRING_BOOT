package com.tecsup.demo.services;

import com.tecsup.demo.domain.entities.Auditoria;
import com.tecsup.demo.domain.persistence.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditoriaService {
    
    @Autowired
    private AuditoriaRepository auditoriaRepository;
    
    public Auditoria saveAuditoria(Auditoria auditoria) {
        return auditoriaRepository.save(auditoria);
    }
    
    public Auditoria createAuditoria(String entidad, Long idRecurso, String usuario, String operacion) {
        Auditoria auditoria = new Auditoria(entidad, idRecurso, LocalDateTime.now(), usuario, operacion);
        return auditoriaRepository.save(auditoria);
    }
    
    public List<Auditoria> getAllAuditorias() {
        return auditoriaRepository.findAll();
    }
    
    public List<Auditoria> getAuditoriasByEntidad(String entidad) {
        return auditoriaRepository.findByEntidad(entidad);
    }
    
    public List<Auditoria> getAuditoriasByOperacion(String operacion) {
        return auditoriaRepository.findByOperacion(operacion);
    }
    
    public List<Auditoria> getAuditoriasByIdRecurso(Long idRecurso) {
        return auditoriaRepository.findByIdRecurso(idRecurso);
    }
}
