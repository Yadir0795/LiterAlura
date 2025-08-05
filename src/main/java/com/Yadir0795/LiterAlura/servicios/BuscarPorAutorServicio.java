package com.Yadir0795.LiterAlura.servicios;

import com.Yadir0795.LiterAlura.dto.LibroDTO;
import com.Yadir0795.LiterAlura.mapper.LibroMapper;
import com.Yadir0795.LiterAlura.repositorios.LibroRepositorio;
import com.Yadir0795.LiterAlura.util.Consola;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuscarPorAutorServicio {

    @Autowired
    private LibroRepositorio libroRepositorio;

    @Autowired
    private LibroMapper libroMapper;

    @Autowired
    private Consola consola;

    public List<LibroDTO> buscarPorNombreAutor() {

        String nombreAutor =consola.leer("Ingresa el nombre del Autor: ");
        var libros = libroRepositorio.buscarLibrosPorNombreAutor(nombreAutor);
        return libroMapper.entidadADTO(libros);
    }
}


