package com.estudiante_programacion.estudiante_programacion.service;


import com.estudiante_programacion.estudiante_programacion.dto.DTOCursoTema;
import com.estudiante_programacion.estudiante_programacion.models.Tema;

public interface ITemaService {

    public void saveTema(Tema tema,Long id_curso);
    public DTOCursoTema getTemasDeCurso(Long idCurso);
    public void editTema(Tema tema);
}
