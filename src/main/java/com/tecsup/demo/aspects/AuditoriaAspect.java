package com.tecsup.demo.aspects;

import com.tecsup.demo.domain.entities.Alumno;
import com.tecsup.demo.domain.entities.Curso;
import com.tecsup.demo.domain.entities.Docente;
import com.tecsup.demo.services.AuditoriaService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
public class AuditoriaAspect {
    
    private static final Logger logger = LoggerFactory.getLogger(AuditoriaAspect.class);
    
    @Autowired
    private AuditoriaService auditoriaService;
    
    private final ThreadLocal<String> transaccionId = ThreadLocal.withInitial(() -> UUID.randomUUID().toString());
    
    @After("execution(* com.tecsup.demo.controllers.*Controller.guardar*(..))")
    public void auditoriaGuardar(JoinPoint joinPoint) throws Throwable {
        registrarAuditoria(joinPoint, "GUARDAR");
    }
    
    @After("execution(* com.tecsup.demo.controllers.*Controller.actualizar*(..))")
    public void auditoriaActualizar(JoinPoint joinPoint) throws Throwable {
        registrarAuditoria(joinPoint, "ACTUALIZAR");
    }
    
    @After("execution(* com.tecsup.demo.controllers.*Controller.eliminar*(..))")
    public void auditoriaEliminar(JoinPoint joinPoint) throws Throwable {
        registrarAuditoria(joinPoint, "ELIMINAR");
    }
    
    private void registrarAuditoria(JoinPoint joinPoint, String operacion) {
        try {
            String nombreMetodo = joinPoint.getSignature().getName();
            String tx = transaccionId.get();
            
            Object[] parametros = joinPoint.getArgs();
            Long idRecurso = null;
            String entidad = "desconocida";
            
            // Identificar la entidad y el ID según el tipo de objeto o parámetro
            if (parametros.length > 0) {
                Object primerParametro = parametros[0];
                
                if (primerParametro instanceof Curso) {
                    Curso curso = (Curso) primerParametro;
                    idRecurso = curso.getId();
                    entidad = "Curso";
                } else if (primerParametro instanceof Docente) {
                    Docente docente = (Docente) primerParametro;
                    idRecurso = docente.getId();
                    entidad = "Docente";
                } else if (primerParametro instanceof Alumno) {
                    Alumno alumno = (Alumno) primerParametro;
                    idRecurso = alumno.getId();
                    entidad = "Alumno";
                } else if (primerParametro instanceof Long) {
                    // Para métodos que reciben Long como primer parámetro (eliminar, editar)
                    idRecurso = (Long) primerParametro;
                    // Intentar deducir la entidad del nombre del método o controlador
                    String targetClass = joinPoint.getTarget().getClass().getSimpleName();
                    if (targetClass.contains("Curso")) {
                        entidad = "Curso";
                    } else if (targetClass.contains("Docente")) {
                        entidad = "Docente";
                    } else if (targetClass.contains("Alumno")) {
                        entidad = "Alumno";
                    }
                }
            }
            
            String traza = "tx[" + tx + "] - " + nombreMetodo;
            logger.info(traza + "(): registrando auditoria de " + operacion + " en " + entidad + " (ID: " + idRecurso + ")");
            
            // Guardar la auditoria
            auditoriaService.createAuditoria(entidad, idRecurso, "usuario", operacion);
            
            logger.info(traza + "(): auditoria registrada exitosamente");
        } catch (Exception e) {
            logger.error("Error al registrar auditoria: " + e.getMessage(), e);
        }
    }
}
