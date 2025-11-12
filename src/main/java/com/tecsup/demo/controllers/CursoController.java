package com.tecsup.demo.controllers;

import com.tecsup.demo.domain.entities.Curso;
import com.tecsup.demo.services.CursoService;
import com.tecsup.demo.services.ExportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private ExportService exportService;

    @GetMapping
    public String listarCursos(@RequestParam(required = false) String buscar, Model model) {
        List<Curso> cursos;
        if (buscar != null && !buscar.isEmpty()) {
            cursos = cursoService.searchCursos(buscar);
            model.addAttribute("termino", buscar);
        } else {
            cursos = cursoService.getAllCursos();
        }
        model.addAttribute("cursos", cursos);
        return "cursos/listado";
    }

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {
        model.addAttribute("curso", new Curso());
        return "cursos/formulario";
    }

    @PostMapping("/guardar")
    public String guardarCurso(@Valid @ModelAttribute("curso") Curso curso,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            return "cursos/formulario";
        }
        cursoService.saveCurso(curso);
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    public String editarFormulario(@PathVariable Long id, Model model) {
        Optional<Curso> curso = cursoService.getCursoById(id);
        if (curso.isPresent()) {
            model.addAttribute("curso", curso.get());
            return "cursos/formulario";
        }
        return "redirect:/cursos";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarCurso(@PathVariable Long id,
                                  @Valid @ModelAttribute("curso") Curso curso,
                                  BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "cursos/formulario";
        }
        curso.setId(id);
        cursoService.updateCurso(id, curso);
        return "redirect:/cursos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.deleteCurso(id);
        return "redirect:/cursos";
    }

    @GetMapping("/exportar/pdf")
    public ResponseEntity<byte[]> exportarPDF() {
        try {
            List<Curso> cursos = cursoService.getAllCursos();
            byte[] pdf = exportService.exportCursosAsPDF(cursos);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "cursos.pdf");
            
            return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/exportar/excel")
    public ResponseEntity<byte[]> exportarExcel() {
        try {
            List<Curso> cursos = cursoService.getAllCursos();
            byte[] excel = exportService.exportCursosAsExcel(cursos);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            headers.setContentDispositionFormData("attachment", "cursos.xlsx");
            
            return new ResponseEntity<>(excel, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
