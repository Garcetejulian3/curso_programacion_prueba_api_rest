package com.estudiante_programacion.estudiante_programacion.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.estudiante_programacion.estudiante_programacion.models.Curso;
import com.estudiante_programacion.estudiante_programacion.repository.ICursoRepository;
@Service
public class CursoService implements ICursoService{

    @Autowired
    ICursoRepository cursoRepo;

    @Override
    public void saveCurso(Curso curso) {
        cursoRepo.save(curso);
    }

    @Override
    public List<Curso> getCursos() {
        List<Curso> listaCursos = cursoRepo.findAll();
        return listaCursos;
    }

    @Override
    public List<Curso> getCursosByJavaName() {
    String nombreClave = "java"; // palabra fija
    List<Curso> listaCursos = cursoRepo.findAll();// traigo la lista de cursos en la base de datos
    List<Curso> listaCursosResultado = new ArrayList<>();// creo una nueva lista donde voy a guardar los que tengan java de nombre

    for (Curso curso : listaCursos) {
        if (curso.getNombre() != null) {
            String cursoNombre = curso.getNombre().toLowerCase(); // convierto todo a minusculas

            if (cursoNombre.contains(nombreClave)) { //busco si tiene java en el texto 
                listaCursosResultado.add(curso); // agrego a la lista resultado
            }
        }
    }

    return listaCursosResultado;
}


    @Override
    public void editCursos(Curso curso) {
        this.cursoRepo.save(curso);
    }

}
