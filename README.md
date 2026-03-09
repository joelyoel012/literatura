# Literatura

Aplicacion de consola en Java con Spring Boot para buscar libros en Gutendex y guardar resultados en PostgreSQL.

## Funcionalidades

- Buscar libro por titulo consumiendo la API de Gutendex.
- Guardar autor y libro en base de datos.
- Listar libros registrados.
- Listar autores registrados.
- Listar autores vivos en un ano determinado.
- Listar libros por idioma (`es`, `en`, `fr`, `pt`).

## Tecnologias

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Jackson
- Maven Wrapper (`mvnw`, `mvnw.cmd`)

## Requisitos

- JDK 17 instalado
- PostgreSQL disponible

## Configuracion

La app usa variables de entorno definidas en `src/main/resources/application.properties`:

- `DB_HOST` (ejemplo: `localhost:5432`)
- `DB_USER`
- `DB_PASSWORD`

Base configurada:

- URL: `jdbc:postgresql://${DB_HOST}/literatura`
- Esquema: `spring.jpa.hibernate.ddl-auto=update`

## Ejecucion (Windows PowerShell)

```powershell
$env:DB_HOST="localhost:5432"
$env:DB_USER="postgres"
$env:DB_PASSWORD="tu_password"
.\mvnw.cmd spring-boot:run
```

## Uso

Al iniciar la aplicacion se muestra un menu con opciones numeradas para consultar y registrar informacion de libros y autores.

## Repositorio

Remote esperado:

- `https://github.com/joelyoel012/literatura.git`

