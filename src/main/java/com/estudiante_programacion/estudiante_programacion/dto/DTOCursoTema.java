package com.estudiante_programacion.estudiante_programacion.dto;

import java.util.List;

import com.estudiante_programacion.estudiante_programacion.models.Tema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DTOCursoTema {

    private Long id_curso;
    private String nombre;
    private List<Tema>listaTemaDeCurso;
}
