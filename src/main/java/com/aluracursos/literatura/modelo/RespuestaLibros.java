package com.aluracursos.literatura.modelo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RespuestaLibros(
        @JsonAlias("count") int cuenta,
        @JsonAlias("results") List<DatosLibro> resultado
) {
}