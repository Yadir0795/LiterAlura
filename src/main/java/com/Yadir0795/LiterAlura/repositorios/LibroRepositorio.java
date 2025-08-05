package com.Yadir0795.LiterAlura.repositorios;

import com.Yadir0795.LiterAlura.entidades.LibroEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LibroRepositorio extends JpaRepository<LibroEntidad, Long> {

    @Query("SELECT l FROM LibroEntidad l WHERE l.lenguaje = :idioma")
    List<LibroEntidad> findForLanguaje(String idioma);

    @Query("SELECT l FROM LibroEntidad l JOIN l.autores a WHERE LOWER(a.nombre) " +
            "LIKE LOWER(CONCAT('%', :nombreAutor, '%'))")
    List<LibroEntidad> buscarLibrosPorNombreAutor(@Param("nombreAutor") String nombreAutor);


}
