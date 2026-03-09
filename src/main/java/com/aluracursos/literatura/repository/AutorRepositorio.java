package com.aluracursos.literatura.repository;

import com.aluracursos.literatura.modelo.Autor;
import com.aluracursos.literatura.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AutorRepositorio extends JpaRepository<Autor, Long> {
    Optional<Autor> findByAutor(String titulo);
    @Query("SELECT DISTINCT l FROM Autor a JOIN a.libros l")
    List<Libro> obtenerLibrosRegistrados();
    @Query("SELECT a FROM Autor a")
    List<Autor> obtenerAutoresRegistrados();

    @Query("SELECT a FROM Autor a WHERE a.fechaDeNacimiento <= :anio AND (a.fechaDeFallecimiento = 0 OR a.fechaDeFallecimiento >= :anio)")
    List<Autor> obtenerAutoresVivosPorDeterminadoAnio(int anio);

    @Query("SELECT l FROM Autor a JOIN a.libros l WHERE l.Idioma ILIKE %:idioma%")
    List<Libro> obtenerLibroPorIdioma(String idioma);

}
