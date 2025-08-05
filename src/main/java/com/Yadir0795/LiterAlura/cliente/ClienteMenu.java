package com.Yadir0795.LiterAlura.cliente;

import com.Yadir0795.LiterAlura.modelos.Libro;
import com.Yadir0795.LiterAlura.servicios.*;
import com.Yadir0795.LiterAlura.util.ClienteHttp;
import com.Yadir0795.LiterAlura.util.Consola;
import com.Yadir0795.LiterAlura.util.Impresora;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClienteMenu {

    private final Consola consola;
    @Autowired
    private BuscarLibroPorNombreServicio buscarLibroPorNombreServicio;
    @Autowired
    private ListarLibrosRegistradosServicio listarLibrosRegistradosServicio;
    @Autowired
    private BuscarPorAutorServicio buscarPorAutorServicio;
    @Autowired
    private ListarAutoresRegistradosServicio listarAutoresRegistradosServicio;
    @Autowired
    private ListarLibrosPorIdiomaServicio listarLibrosPorIdiomaServicio;





    public ClienteMenu(Consola consola, BuscarLibroPorNombreServicio buscarLibroPorNombreServicio) {
        this.consola = consola;
        this.buscarLibroPorNombreServicio = buscarLibroPorNombreServicio;
    }

    @PostConstruct
    public void iniciarMenu() {
        menu();
    }

    public void menu() {
        int opcion = -1;
        while (opcion != 0) {
            var menu = """
                    Elija la opción a través de su número:
                        1.- Buscar libro por título
                        2.- Lista libros registrados
                        3.- Lista libros por autor
                        4.- Lista autores registrados
                        5.- Listar libros por idioma
                        0 - Salir
                        """;
            System.out.println(menu);
            opcion = consola.leerEntero("Digita una opción: ");

            switch (opcion) {
                case 1 -> {
                    var libros = buscarLibroPorNombreServicio.buscarYGuardarLibrosPorNombre();
                    Impresora.imprimirLibros(libros);
                }
                case 2 -> {
                    var librosRegistrados = listarLibrosRegistradosServicio.obtenerLibrosRegistrados();
                    Impresora.imprimirLibrosRegistrados(librosRegistrados);
                }
                case 3 -> {

                    var libros = buscarPorAutorServicio.buscarPorNombreAutor();
                    Impresora.imprimirLibrosRegistrados(libros);
                }
                case 4 -> {

                    var autores = listarAutoresRegistradosServicio.listarAutores();
                    Impresora.imprimirAutoresRegistrados(autores);
                }
                case 5 -> {
                    var librosPorIdioma = listarLibrosPorIdiomaServicio.listarLibrosPorIdioma();
                    Impresora.imprimirLibrosRegistrados(librosPorIdioma);
                }

                case 0 -> System.out.println("Adiós, vuelva pronto...");
                default -> System.out.println("Opción inválida");
            }
        }
    }
}

