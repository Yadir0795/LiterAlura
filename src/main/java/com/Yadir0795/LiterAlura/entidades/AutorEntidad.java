package com.Yadir0795.LiterAlura.entidades;


import com.Yadir0795.LiterAlura.modelos.Autor;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Autores")
public class AutorEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer fechaNacimiento;
    private Integer fechaFallecimiento;

    @ManyToMany(mappedBy = "autores", fetch = FetchType.EAGER)
    private List<LibroEntidad> libros = new ArrayList<>();

    public AutorEntidad() {}

    public AutorEntidad(Autor autor) {
        this.nombre = autor.name();
        this.fechaNacimiento = (autor.birthYear() != null) ? autor.birthYear() : 1980;
        this.fechaFallecimiento = (autor.deathYear() != null) ? autor.deathYear() : 2100;
    }

    // Getters y Setters

    public Long getId() {return id;}
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Integer fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public Integer getFechaFallecimiento() { return fechaFallecimiento; }
    public void setFechaFallecimiento(Integer fechaFallecimiento) { this.fechaFallecimiento = fechaFallecimiento; }

    public List<LibroEntidad> getLibros() { return libros; }
    public void setLibros(List<LibroEntidad> libros) { this.libros = libros; }


}

