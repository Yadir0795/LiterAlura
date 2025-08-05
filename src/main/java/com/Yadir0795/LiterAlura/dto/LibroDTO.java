package com.Yadir0795.LiterAlura.dto;

import java.util.List;

public record LibroDTO(
        String titulo,
        String lenguaje,
        Integer descargas,
        List<String> autores
) {}

