package com.estudiante_programacion.estudiante_programacion.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Tema {
/*La clase tema tiene los siguientes atributos: id_tema, nombre, descripcion*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_tema;
    private String nombre;
    private String descripcion;
    @ManyToOne 
    @JoinColumn(name="id_curso")
    @com.fasterxml.jackson.annotation.JsonBackReference
    private Curso curso;

}
