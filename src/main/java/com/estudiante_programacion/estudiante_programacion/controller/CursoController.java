package com.estudiante_programacion.estudiante_programacion.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.estudiante_programacion.estudiante_programacion.models.Curso;
import com.estudiante_programacion.estudiante_programacion.service.CursoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class CursoController {

    @Autowired
    CursoService cursoService;

    @PostMapping("/curso/crear")
    public String saveCurso(@RequestBody Curso curso) {
        cursoService.saveCurso(curso);
        
        return "Curso "+ curso.getNombre() + " fue guardado correctamente";
    }

    @GetMapping("/curso/cursos")
    public List<Curso> getCursos() {
        List<Curso> listaCursos = cursoService.getCursos();
        return listaCursos;
    }
    
    @GetMapping("/curso/java")
    public List<Curso> getCursosByNameJava() {
        List<Curso> listaCursos = cursoService.getCursosByJavaName();
        return listaCursos;
    }

    @PutMapping("/curso/editar")
    public String editCurso(@RequestBody Curso curso) {
        cursoService.editCursos(curso);
        
        return "El curso. " + curso.getNombre() + " fue editado correctamente";
    }
    
}
