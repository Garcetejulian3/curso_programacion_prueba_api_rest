package com.estudiante_programacion.estudiante_programacion.service;

import java.util.List;

import com.estudiante_programacion.estudiante_programacion.models.Curso;

public interface ICursoService {

    // guardar curso
    public void saveCurso(Curso curso);
    // obtener todos los cursos
    public List<Curso> getCursos();
    // obtener todos los curso con la palabra java en su nombre
    public List<Curso> getCursosByJavaName();
    // modificar los datos de un curso 
    public void editCursos(Curso curso);
}
