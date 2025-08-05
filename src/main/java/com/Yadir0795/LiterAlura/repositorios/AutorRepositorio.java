package com.Yadir0795.LiterAlura.repositorios;

import com.Yadir0795.LiterAlura.entidades.AutorEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AutorRepositorio extends JpaRepository<AutorEntidad, Long> {

    @Query("SELECT a FROM AutorEntidad a WHERE :anio between a.fechaNacimiento AND a.fechaFallecimiento")
    List<AutorEntidad> findForYear(int anio);


}
