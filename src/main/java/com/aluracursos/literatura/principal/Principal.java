package com.aluracursos.literatura.principal;

import com.aluracursos.literatura.modelo.Autor;
import com.aluracursos.literatura.modelo.Libro;
import com.aluracursos.literatura.modelo.RespuestaLibros;
import com.aluracursos.literatura.repository.AutorRepositorio;
import com.aluracursos.literatura.servicio.ConsumoAPI;
import com.aluracursos.literatura.servicio.ConvierteDatos;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Principal {

    Scanner lectura = new Scanner(System.in);

    final String URL_BASE = "https://gutendex.com/books/?languages=es,en,fr,pt";

    ConvierteDatos convertir = new ConvierteDatos();
    ConsumoAPI consumirAPI = new ConsumoAPI();

    AutorRepositorio repositorio;

    public Principal(AutorRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void mostrarResultados(){
        var opcion = -1;


        while(opcion != 0){

            String text = """
                 Elije la opcion a traves de su numero:
                 1- buscar libro por titulo
                 2- listar libros registrados
                 3- listar autores registrados
                 4- listar autores vivos en un determinado año
                 5- listar libros por idioma
                 0- salir
                 \s""";
            System.out.println(text);
            opcion = lectura.nextInt();
            lectura.nextLine();
            switch (opcion){
                case 1:
                    buscarLibrosPorTitulo();
                    break;
                case 2:
                    listarLibrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosPorDeterminadoAnio();
                    break;
                case 5:
                    listarLibroPorIdioma();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }

        }

    }




    private void buscarLibrosPorTitulo() {
        System.out.println("Ingrese el titulo del libro a buscar:");
        String titulo = lectura.nextLine();
        System.out.println("Buscando libro: " + titulo);
        String json = consumirAPI.buscarDatos(URL_BASE + "&search=" + URLEncoder.encode(titulo, StandardCharsets.UTF_8));
        System.out.println(json);
        RespuestaLibros libro = convertir.obtenerDatos(json, RespuestaLibros.class);
        System.out.println(libro);
        Libro libros = libro.resultado().stream()
                        .map(Libro::new).findFirst().orElse(null);
        if (libros == null) {
            System.out.println("Libro no encontrado");
            return;
        }
        Autor autorDelLibro = libros.getAutor();
        Autor autor = repositorio.findByAutor(autorDelLibro.getAutor())
                .orElse(autorDelLibro);

        // Agregar libro a la lista del autor
        autor.getLibros().add(libros);
        libros.setAutor(autor);

        // Guarda autor y libro automáticamente con cascade
        repositorio.save(autor);

        System.out.printf("""
                
                ---------LIBRO------------
                Titulo: %s
                Autor: %s
                Idiomas: %s
                Numero de descargas: %.0f
                ------------------------
                
                """, libros.getTitulo(),
                libros.getAutor().getAutor(),
                String.join(", ", libros.getIdioma()),
                libros.getNumeroDeDescargas());

        System.out.println("Libro guardado: " + libros.getTitulo());
        //----------- pendiente para hacer el author.setLibros
//        List<Libro> libros = libro.resultado().stream()
//                .map(Libro::new)
//                .collect(Collectors.toList());

        //----------


    }

    private void listarLibrosRegistrados(){
        List<Libro> libros = repositorio.obtenerLibrosRegistrados();
        libros.stream()
                .forEach(e -> System.out.printf("""
                
                ---------LIBRO------------
                Titulo: %s
                Autor: %s
                Idiomas: %s
                Numero de descargas: %.0f
                ------------------------
                
                """, e.getTitulo(),
                        e.getAutor().getAutor(),
                        String.join(", ", e.getIdioma()),
                        e.getNumeroDeDescargas()));
    }

    private void listarAutoresRegistrados()
    {
        List<Autor> autores = repositorio.obtenerAutoresRegistrados();
        autores.stream()
                .forEach(e -> System.out.printf("""
                
                Autor: %s
                Fecha de nacimiento : %s
                Fecha de fallecimiento: %s
                Libros: %s
                
                """, e.getAutor(),
                        e.getFechaDeNacimiento(),
                        e.getFechaDeFallecimiento(),
                        e.getLibros()));
    }

    private void listarAutoresVivosPorDeterminadoAnio(){
        System.out.println("Ingrese el año vivo de autor(es) que desea buscar");
        int anio = lectura.nextInt();
        List<Autor> autores = repositorio.obtenerAutoresVivosPorDeterminadoAnio(anio);
        autores.stream()
                .forEach(e -> System.out.printf("""
                
                Autor: %s
                Fecha de nacimiento : %s
                Fecha de fallecimiento: %s
                Libros: %s
                
                """, e.getAutor(),
                        e.getFechaDeNacimiento(),
                        e.getFechaDeFallecimiento(),
                        e.getLibros()));
    }

    private void listarLibroPorIdioma()
    {
        System.out.println("""
        Ingrese et idioma para buscar los libros:
        es- espanol
        en- inglés
        fr- frances
        pt- portugués
        """);
        String idioma = lectura.nextLine();
        List<Libro> lenguajes = repositorio.obtenerLibroPorIdioma(idioma);

        lenguajes.stream()
            .forEach(e -> System.out.printf("""
                
                ---------LIBRO------------
                Titulo: %s
                Autor: %s
                Idiomas: %s
                Numero de descargas: %.0f
                ------------------------
                
                """, e.getTitulo(),
                    e.getAutor().getAutor(),
                    String.join(", ", e.getIdioma()),
                    e.getNumeroDeDescargas()));

    }

}
