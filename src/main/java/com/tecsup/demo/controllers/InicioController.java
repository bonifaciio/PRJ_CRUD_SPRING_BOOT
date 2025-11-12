package com.tecsup.demo.controllers;

import com.tecsup.demo.services.AlumnoService;
import com.tecsup.demo.services.CursoService;
import com.tecsup.demo.services.DocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private DocenteService docenteService;

    @Autowired
    private AlumnoService alumnoService;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("totalCursos", cursoService.getAllCursos().size());
        model.addAttribute("totalDocentes", docenteService.getAllDocentes().size());
        model.addAttribute("totalAlumnos", alumnoService.getAllAlumnos().size());
        return "inicio";
    }
}
