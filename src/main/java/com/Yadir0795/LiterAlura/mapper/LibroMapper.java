package com.Yadir0795.LiterAlura.mapper;

import com.Yadir0795.LiterAlura.dto.LibroDTO;
import com.Yadir0795.LiterAlura.entidades.LibroEntidad;
import com.Yadir0795.LiterAlura.modelos.Libro;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class LibroMapper {

    // Convierte Modelo (Libro) a Entidad (LibroEntidad)
    public LibroEntidad modeloAEntidad(Libro libro) {
        return new LibroEntidad(libro);
    }

    // Convierte una entidad a DTO
    public LibroDTO entidadADTO(LibroEntidad entidad) {
        List<String> autoresNombres = entidad.getAutores()
                .stream()
                .map(a -> a.getNombre())
                .collect(Collectors.toList());

        return new LibroDTO(
                entidad.getTituloLibro(),
                entidad.getLenguaje(),
                entidad.getDescargas(),
                autoresNombres
        );
    }

    // Convierte lista de entidades a lista de DTOs
    public List<LibroDTO> entidadADTO(List<LibroEntidad> entidades) {
        return entidades.stream()
                .map(this::entidadADTO)
                .collect(Collectors.toList());
    }
}


