package com.estudiante_programacion.estudiante_programacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.estudiante_programacion.estudiante_programacion.models.Curso;
@Repository
public interface ICursoRepository extends JpaRepository<Curso,Long> {

}
