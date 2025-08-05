package com.Yadir0795.LiterAlura.servicios;

import com.Yadir0795.LiterAlura.entidades.LibroEntidad;
import com.Yadir0795.LiterAlura.mapper.LibroMapper;
import com.Yadir0795.LiterAlura.modelos.Libro;
import com.Yadir0795.LiterAlura.modelos.Resultados;
import com.Yadir0795.LiterAlura.repositorios.LibroRepositorio;
import com.Yadir0795.LiterAlura.util.ClienteHttp;
import com.Yadir0795.LiterAlura.util.Consola;
import com.Yadir0795.LiterAlura.util.DeserializadorJson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuscarLibroPorNombreServicio {

    private final String URL_BASE = "https://gutendex.com/books/?search=";

    @Autowired
    private Consola consola;

    @Autowired
    private ClienteHttp clienteHttp;

    @Autowired
    private LibroRepositorio libroRepositorio;

    @Autowired
    private LibroMapper libroMapper;

    public List<Libro> buscarYGuardarLibrosPorNombre() {
        var titulo = consola.leer("Ingresa el nombre del libro que deseas buscar: ");
        titulo = titulo.replace(" ", "%20");
        var url = URL_BASE + titulo;

        var json = clienteHttp.ApiConexion(url);
        if (json == null || json.isEmpty()) {
            System.out.println("Error al obtener los datos de la API.");
            return List.of();
        }

        Resultados resultados = DeserializadorJson.deJsonAObjeto(json, Resultados.class);
        List<Libro> libros = resultados.getResultados();

        for (Libro libro : libros) {
            LibroEntidad entidad = libroMapper.modeloAEntidad(libro);
            libroRepositorio.save(entidad);
        }

        return libros;
    }
}

