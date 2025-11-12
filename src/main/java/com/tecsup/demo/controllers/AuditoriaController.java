package com.tecsup.demo.controllers;

import com.tecsup.demo.services.AuditoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auditorias")
public class AuditoriaController {
    
    @Autowired
    private AuditoriaService auditoriaService;
    
    @GetMapping
    public String listarAuditorias(Model model) {
        model.addAttribute("auditorias", auditoriaService.getAllAuditorias());
        return "auditorias/listado";
    }
    
    @GetMapping("/cursos")
    public String listarAuditoriasCursos(Model model) {
        model.addAttribute("auditorias", auditoriaService.getAuditoriasByEntidad("Curso"));
        model.addAttribute("entidad", "Curso");
        return "auditorias/listado";
    }
    
    @GetMapping("/docentes")
    public String listarAuditoriasDocentes(Model model) {
        model.addAttribute("auditorias", auditoriaService.getAuditoriasByEntidad("Docente"));
        model.addAttribute("entidad", "Docente");
        return "auditorias/listado";
    }
    
    @GetMapping("/alumnos")
    public String listarAuditoriasAlumnos(Model model) {
        model.addAttribute("auditorias", auditoriaService.getAuditoriasByEntidad("Alumno"));
        model.addAttribute("entidad", "Alumno");
        return "auditorias/listado";
    }
}
