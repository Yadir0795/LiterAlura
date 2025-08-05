package com.Yadir0795.LiterAlura.servicios;

import com.Yadir0795.LiterAlura.dto.AutorDTO;
import com.Yadir0795.LiterAlura.entidades.AutorEntidad;
import com.Yadir0795.LiterAlura.mapper.AutorMapper;
import com.Yadir0795.LiterAlura.repositorios.AutorRepositorio;
import com.Yadir0795.LiterAlura.util.Consola;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarAutoresRegistradosServicio {

    @Autowired
    private AutorRepositorio autorRepositorio;

    @Autowired
    private AutorMapper autorMapper;

    @Autowired
    private Consola consola;

    public List<AutorDTO> listarAutores() {
        System.out.println("Listando autores registrados en la base de datos...");
        List<AutorEntidad> entidades = autorRepositorio.findAll();
        return autorMapper.entidadADTO(entidades);
    }
}

