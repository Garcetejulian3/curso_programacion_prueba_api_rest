package com.estudiante_programacion.estudiante_programacion.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.estudiante_programacion.estudiante_programacion.dto.DTOCursoTema;
import com.estudiante_programacion.estudiante_programacion.models.Curso;
import com.estudiante_programacion.estudiante_programacion.models.Tema;
import com.estudiante_programacion.estudiante_programacion.repository.ICursoRepository;
import com.estudiante_programacion.estudiante_programacion.repository.ITemaRepository;

@Service
public class TemaService implements ITemaService{


    @Autowired
    ITemaRepository temaRepo;

    @Autowired
    ICursoRepository cursoRepo;

    @Override
    public void saveTema(Tema tema,Long id_curso) {
        Curso curso = cursoRepo.findById(id_curso).orElse(null);
        tema.setCurso(curso);
        temaRepo.save(tema);
    }

    @Override
    public DTOCursoTema getTemasDeCurso(Long idCurso) {
        // busco el curso en la base de datos
        Optional<Curso> cursoOpt = cursoRepo.findById(idCurso);
        // por si el curso no existe 
        if (!cursoOpt.isPresent()) {
        throw new RuntimeException("Curso no encontrado con id: " + idCurso);
        }

        Curso curso = cursoOpt.get();
        // creo el dto curso temas
        DTOCursoTema dtoCursoTema = new DTOCursoTema();
        dtoCursoTema.setId_curso(curso.getId_curso());
        dtoCursoTema.setNombre(curso.getNombre());
        dtoCursoTema.setListaTemaDeCurso(curso.getListaDeTemas());


        return dtoCursoTema;
    }

    @Override
    public void editTema(Tema tema) {
        this.temaRepo.save(tema);
    }

}
