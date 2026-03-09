package com.aluracursos.literatura.modelo;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    @ManyToOne
    private Autor autor;
    private String Idioma;
    private double numeroDeDescargas;

    public Libro() {}

    public Libro(DatosLibro libro){
        this.titulo = libro.titulo();
        this.autor = libro.autor().stream()
                .findFirst()
                .map(Autor::new)
                .orElse(null);
        this.Idioma = libro.Idioma().stream()
                .findFirst()
                .orElse(null);
        this.numeroDeDescargas = libro.numeroDeDescargas();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getIdioma() {
        return Idioma;
    }

    public void setIdioma(String idioma) {
        Idioma = idioma;
    }

    public double getNumeroDeDescargas() {
        return numeroDeDescargas;
    }

    public void setNumeroDeDescargas(double numeroDeDescargas) {
        this.numeroDeDescargas = numeroDeDescargas;
    }

    @Override
    public String toString() {
        return titulo;
    }
}
