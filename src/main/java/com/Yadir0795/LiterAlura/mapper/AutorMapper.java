package com.Yadir0795.LiterAlura.mapper;

import com.Yadir0795.LiterAlura.dto.AutorDTO;
import com.Yadir0795.LiterAlura.entidades.AutorEntidad;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AutorMapper {

    // Convierte Entidad a DTO
    public AutorDTO entidadADTO(AutorEntidad entidad) {
        List<String> titulosLibros = entidad.getLibros()
                .stream()
                .map(l -> l.getTituloLibro())
                .collect(Collectors.toList());

        return new AutorDTO(
                entidad.getNombre(),
                entidad.getFechaNacimiento(),
                entidad.getFechaFallecimiento(),
                titulosLibros
        );
    }

    //Metodo adicional para convertir las listas
    public List<AutorDTO> entidadADTO(List<AutorEntidad> entidades) {
        return entidades.stream()
                .map(this::entidadADTO)
                .collect(Collectors.toList());
    }
}

