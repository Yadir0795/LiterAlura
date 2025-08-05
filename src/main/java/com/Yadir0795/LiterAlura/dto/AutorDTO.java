package com.Yadir0795.LiterAlura.dto;

import java.util.List;

public record AutorDTO(
        String nombre,
        Integer fechaNacimiento,
        Integer fechaFallecimiento,
        List<String> libros
) {}
