package com.Yadir0795.LiterAlura.servicios;

import com.Yadir0795.LiterAlura.dto.LibroDTO;
import com.Yadir0795.LiterAlura.entidades.LibroEntidad;
import com.Yadir0795.LiterAlura.mapper.LibroMapper;
import com.Yadir0795.LiterAlura.repositorios.LibroRepositorio;
import com.Yadir0795.LiterAlura.util.Consola;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarLibrosPorIdiomaServicio {

    @Autowired
    private LibroRepositorio libroRepositorio;

    @Autowired
    private LibroMapper libroMapper;

    @Autowired
    private Consola consola;

    public List<LibroDTO> listarLibrosPorIdioma() {
        System.out.println("""
                Elige un idioma:
                1 - Inglés (en)
                2 - Español (es)
                3 - Francés (fr)
                """);

        int opcion = consola.leerEntero("Digita una opción: ");
        String idioma;

        switch (opcion) {
            case 1 -> idioma = "en";
            case 2 -> idioma = "es";
            case 3 -> idioma = "fr";
            default -> {
                System.out.println("Opción inválida. Se usará inglés por defecto.");
                idioma = "en";
            }
        }

        List<LibroEntidad> libros = libroRepositorio.findForLanguaje(idioma);

        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros registrados en ese idioma.");
            return List.of();
        }

        return libroMapper.entidadADTO(libros);
    }
}
