package com.aluracursos.literatura.servicio;

public interface IConvertirDatos {
    <T> T obtenerDatos(String json, Class<T> clase);
}
