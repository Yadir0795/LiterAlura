package com.Yadir0795.LiterAlura.util;

import com.Yadir0795.LiterAlura.dto.AutorDTO;
import com.Yadir0795.LiterAlura.dto.LibroDTO;
import com.Yadir0795.LiterAlura.modelos.Libro;
import com.Yadir0795.LiterAlura.modelos.Autor;
import java.util.List;

public class Impresora {

    public static void imprimirLibros(List<Libro> libros) {
        if (libros == null || libros.isEmpty()) {
            System.out.println("No se encontraron libros.");
            return;
        }

        System.out.println("\n📚 Libros encontrados:");
        for (Libro libro : libros) {
            System.out.println("--------------------------------");
            System.out.println("🔹 Título: " + libro.title());
            System.out.println("🔹 ID: " + libro.id());
            System.out.println("🔹 Idiomas: " + String.join(", ", libro.languages()));
            System.out.println("🔹 Descargas: " + libro.download());

            if (libro.autores() != null && !libro.autores().isEmpty()) {
                System.out.println("🔹 Autores:");
                for (Autor autor : libro.autores()) {
                    System.out.println("   • " + autor.name() + " (" + autor.birthYear()+ " - " + autor.deathYear() + ")");
                }
            } else {
                System.out.println("🔹 Autores: No disponibles");
            }
        }
        System.out.println("--------------------------------");
    }

    public static void imprimirLibrosRegistrados(List<LibroDTO> libros) {
        if (libros == null || libros.isEmpty()) {
            System.out.println("No hay libros registrados en la base de datos.");
            return;
        }

        System.out.println("\n📚 Libros registrados:");
        for (LibroDTO libro : libros) {
            System.out.println("--------------------------------");
            System.out.println("🔹 Título: " + libro.titulo());
            System.out.println("🔹 Idioma: " + libro.lenguaje());
            System.out.println("🔹 Descargas: " + libro.descargas());
            System.out.println("🔹 Autores: " + String.join(", ", libro.autores()));
        }
        System.out.println("--------------------------------");
    }

    public static void imprimirAutoresRegistrados(List<AutorDTO> autores) {
        if (autores == null || autores.isEmpty()) {
            System.out.println("No hay autores registrados en la base de datos.");
            return;
        }

        System.out.println("\n👤 Autores registrados:");
        for (AutorDTO autor : autores) {
            System.out.println("--------------------------------");
            System.out.println("🔹 Nombre: " + autor.nombre());
            System.out.println("🔹 Año de nacimiento: " + (autor.fechaNacimiento() != null ? autor.fechaNacimiento() : "Desconocido"));
            System.out.println("🔹 Año de fallecimiento: " + (autor.fechaFallecimiento() != null ? autor.fechaFallecimiento() : "Desconocido"));
            System.out.println("🔹 Libros: " + (autor.libros().isEmpty()
                    ? "Ninguno"
                    : String.join(", ", autor.libros())));

        }
        System.out.println("--------------------------------");
    }


}
