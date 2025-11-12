package com.tecsup.demo.config;

import com.tecsup.demo.domain.entities.Alumno;
import com.tecsup.demo.domain.entities.Curso;
import com.tecsup.demo.domain.entities.Docente;
import com.tecsup.demo.domain.persistence.AlumnoRepository;
import com.tecsup.demo.domain.persistence.CursoRepository;
import com.tecsup.demo.domain.persistence.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private DocenteRepository docenteRepository;

    @Autowired
    private AlumnoRepository alumnoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Cargar Cursos
        if (cursoRepository.count() == 0) {
            Curso curso1 = new Curso();
            curso1.setNombre("Programmer");
            curso1.setCreditos(5);
            cursoRepository.save(curso1);

            Curso curso2 = new Curso();
            curso2.setNombre("Developer");
            curso2.setCreditos(5);
            cursoRepository.save(curso2);

            Curso curso3 = new Curso();
            curso3.setNombre("Expert");
            curso3.setCreditos(5);
            cursoRepository.save(curso3);

            System.out.println("✓ Cursos iniciales cargados correctamente");
        }

        // Cargar Docentes
        if (docenteRepository.count() == 0) {
            Docente docente1 = new Docente();
            docente1.setNombre("Juan Pérez");
            docente1.setEmail("juan@tecsup.com");
            docente1.setEspecialidad("Programación");
            docenteRepository.save(docente1);

            Docente docente2 = new Docente();
            docente2.setNombre("María López");
            docente2.setEmail("maria@tecsup.com");
            docente2.setEspecialidad("Bases de Datos");
            docenteRepository.save(docente2);

            Docente docente3 = new Docente();
            docente3.setNombre("Carlos García");
            docente3.setEmail("carlos@tecsup.com");
            docente3.setEspecialidad("Desarrollo Web");
            docenteRepository.save(docente3);

            System.out.println("✓ Docentes iniciales cargados correctamente");
        }

        // Cargar Alumnos
        if (alumnoRepository.count() == 0) {
            Alumno alumno1 = new Alumno();
            alumno1.setNombre("Luis Rodriguez");
            alumno1.setEmail("luis@estudiante.com");
            alumno1.setCarrera("Ingeniería en Sistemas");
            alumnoRepository.save(alumno1);

            Alumno alumno2 = new Alumno();
            alumno2.setNombre("Ana Martínez");
            alumno2.setEmail("ana@estudiante.com");
            alumno2.setCarrera("Ingeniería en Sistemas");
            alumnoRepository.save(alumno2);

            Alumno alumno3 = new Alumno();
            alumno3.setNombre("Pedro Flores");
            alumno3.setEmail("pedro@estudiante.com");
            alumno3.setCarrera("Desarrollo de Software");
            alumnoRepository.save(alumno3);

            System.out.println("✓ Alumnos iniciales cargados correctamente");
        }
    }
}
