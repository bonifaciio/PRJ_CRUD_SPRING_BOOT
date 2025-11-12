package com.tecsup.demo.controllers;

import com.tecsup.demo.domain.entities.Alumno;
import com.tecsup.demo.services.AlumnoService;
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
@RequestMapping("/alumnos")
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    @Autowired
    private ExportService exportService;

    @GetMapping
    public String listarAlumnos(@RequestParam(required = false) String buscar, Model model) {
        List<Alumno> alumnos;
        if (buscar != null && !buscar.isEmpty()) {
            alumnos = alumnoService.searchAlumnos(buscar);
            model.addAttribute("termino", buscar);
        } else {
            alumnos = alumnoService.getAllAlumnos();
        }
        model.addAttribute("alumnos", alumnos);
        return "alumnos/listado";
    }

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {
        model.addAttribute("alumno", new Alumno());
        return "alumnos/formulario";
    }

    @PostMapping("/guardar")
    public String guardarAlumno(@Valid @ModelAttribute("alumno") Alumno alumno,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            return "alumnos/formulario";
        }
        alumnoService.saveAlumno(alumno);
        return "redirect:/alumnos";
    }

    @GetMapping("/editar/{id}")
    public String editarFormulario(@PathVariable Long id, Model model) {
        Optional<Alumno> alumno = alumnoService.getAlumnoById(id);
        if (alumno.isPresent()) {
            model.addAttribute("alumno", alumno.get());
            return "alumnos/formulario";
        }
        return "redirect:/alumnos";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarAlumno(@PathVariable Long id,
                                  @Valid @ModelAttribute("alumno") Alumno alumno,
                                  BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "alumnos/formulario";
        }
        alumno.setId(id);
        alumnoService.updateAlumno(id, alumno);
        return "redirect:/alumnos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAlumno(@PathVariable Long id) {
        alumnoService.deleteAlumno(id);
        return "redirect:/alumnos";
    }

    @GetMapping("/exportar/pdf")
    public ResponseEntity<byte[]> exportarPDF() {
        try {
            List<Alumno> alumnos = alumnoService.getAllAlumnos();
            byte[] pdf = exportService.exportAlumnosAsPDF(alumnos);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "alumnos.pdf");
            
            return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/exportar/excel")
    public ResponseEntity<byte[]> exportarExcel() {
        try {
            List<Alumno> alumnos = alumnoService.getAllAlumnos();
            byte[] excel = exportService.exportAlumnosAsExcel(alumnos);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            headers.setContentDispositionFormData("attachment", "alumnos.xlsx");
            
            return new ResponseEntity<>(excel, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
