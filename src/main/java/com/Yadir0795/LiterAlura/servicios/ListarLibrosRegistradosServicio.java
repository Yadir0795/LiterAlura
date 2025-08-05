package com.Yadir0795.LiterAlura.servicios;

import com.Yadir0795.LiterAlura.dto.LibroDTO;
import com.Yadir0795.LiterAlura.entidades.LibroEntidad;
import com.Yadir0795.LiterAlura.mapper.LibroMapper;
import com.Yadir0795.LiterAlura.repositorios.LibroRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarLibrosRegistradosServicio {

    @Autowired
    private LibroRepositorio libroRepositorio;

    @Autowired
    private LibroMapper libroMapper;

    public List<LibroDTO> obtenerLibrosRegistrados() {
        List<LibroEntidad> entidades = libroRepositorio.findAll();
        return libroMapper.entidadADTO(entidades);
    }
}

