package com.Yadir0795.LiterAlura.entidades;

import com.Yadir0795.LiterAlura.modelos.Autor;
import com.Yadir0795.LiterAlura.modelos.Libro;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "Libros")
public class LibroEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false)
    private long id;

    private String tituloLibro;
    private String lenguaje;
    private Integer descargas;

    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "libros_autores",
            joinColumns = @JoinColumn(name = "libro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<AutorEntidad> autores = new ArrayList<>();

    public LibroEntidad() {}

    public LibroEntidad(Libro libro) {
        this.tituloLibro = libro.title();
        this.descargas = libro.download();

        if (!libro.languages().isEmpty())
            this.lenguaje = libro.languages().get(0);

        for (Autor autor : libro.autores()) {
            AutorEntidad autorEntidad = new AutorEntidad(autor);
            this.autores.add(autorEntidad);
            autorEntidad.getLibros().add(this); // establecer bidireccionalidad
        }
    }

    // Getters y Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTituloLibro() { return tituloLibro; }
    public void setTituloLibro(String tituloLibro) { this.tituloLibro = tituloLibro; }

    public String getLenguaje() { return lenguaje; }
    public void setLenguaje(String lenguaje) { this.lenguaje = lenguaje; }

    public Integer getDescargas() { return descargas; }
    public void setDescargas(Integer descargas) { this.descargas = descargas; }

    public List<AutorEntidad> getAutores() { return autores; }
    public void setAutores(List<AutorEntidad> autores) { this.autores = autores; }
}

