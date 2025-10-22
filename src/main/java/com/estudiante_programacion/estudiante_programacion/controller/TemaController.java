package com.estudiante_programacion.estudiante_programacion.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.estudiante_programacion.estudiante_programacion.dto.DTOCursoTema;
import com.estudiante_programacion.estudiante_programacion.models.Tema;
import com.estudiante_programacion.estudiante_programacion.service.TemaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
public class TemaController {

    @Autowired
    TemaService temaService;

    @PostMapping("/tema/crear/{id_curso}")
    public String saveTema(@RequestBody Tema tema,@PathVariable Long id_curso) {
        temaService.saveTema(tema,id_curso);
        
        return "Tema "+ tema.getNombre() + " fue guardado correctamente";
    }
    
    @GetMapping("/tema/curso/{id_curso}")
    public DTOCursoTema getMethodName(@PathVariable Long id_curso) {
        DTOCursoTema cursoTema = temaService.getTemasDeCurso(id_curso);

        return cursoTema;
    }
    
}
