package com.tecsup.demo.controllers;

import com.tecsup.demo.domain.entities.Docente;
import com.tecsup.demo.services.DocenteService;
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
@RequestMapping("/docentes")
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    @Autowired
    private ExportService exportService;

    @GetMapping
    public String listarDocentes(@RequestParam(required = false) String buscar, Model model) {
        List<Docente> docentes;
        if (buscar != null && !buscar.isEmpty()) {
            docentes = docenteService.searchDocentes(buscar);
            model.addAttribute("termino", buscar);
        } else {
            docentes = docenteService.getAllDocentes();
        }
        model.addAttribute("docentes", docentes);
        return "docentes/listado";
    }

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {
        model.addAttribute("docente", new Docente());
        return "docentes/formulario";
    }

    @PostMapping("/guardar")
    public String guardarDocente(@Valid @ModelAttribute("docente") Docente docente,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            return "docentes/formulario";
        }
        docenteService.saveDocente(docente);
        return "redirect:/docentes";
    }

    @GetMapping("/editar/{id}")
    public String editarFormulario(@PathVariable Long id, Model model) {
        Optional<Docente> docente = docenteService.getDocenteById(id);
        if (docente.isPresent()) {
            model.addAttribute("docente", docente.get());
            return "docentes/formulario";
        }
        return "redirect:/docentes";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarDocente(@PathVariable Long id,
                                   @Valid @ModelAttribute("docente") Docente docente,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "docentes/formulario";
        }
        docente.setId(id);
        docenteService.updateDocente(id, docente);
        return "redirect:/docentes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarDocente(@PathVariable Long id) {
        docenteService.deleteDocente(id);
        return "redirect:/docentes";
    }

    @GetMapping("/exportar/pdf")
    public ResponseEntity<byte[]> exportarPDF() {
        try {
            List<Docente> docentes = docenteService.getAllDocentes();
            byte[] pdf = exportService.exportDocentesAsPDF(docentes);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "docentes.pdf");
            
            return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/exportar/excel")
    public ResponseEntity<byte[]> exportarExcel() {
        try {
            List<Docente> docentes = docenteService.getAllDocentes();
            byte[] excel = exportService.exportDocentesAsExcel(docentes);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            headers.setContentDispositionFormData("attachment", "docentes.xlsx");
            
            return new ResponseEntity<>(excel, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
