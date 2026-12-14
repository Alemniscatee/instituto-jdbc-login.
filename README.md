# Instituto JDBC Login

Sistema academico de consola en Java + JDBC + MySQL con login, permisos por
perfil (ESTUDIANTE / PROFESOR) y registro de calificaciones.

## Requisitos

- JDK 21 o posterior
- MySQL 8.0.16 o posterior
- MySQL Connector/J 8.4.0

## Instalacion del driver

Descargar `mysql-connector-j-8.4.0.jar` desde
https://dev.mysql.com/downloads/connector/j/ y copiarlo en `lib/`.
En IntelliJ: File > Project Structure > Libraries > + > Java y elegir el jar.

## Base de datos

En MySQL ejecutar el script `sql/instituto.sql`. Crea la base `instituto`,
las tablas `estudiantes`, `asignaturas`, `usuarios` y `notas`, y los datos
de prueba.

## Variables de entorno

La clase `conexiones.conectorMySQL` lee `MYSQL_USER`, `MYSQL_PASSWORD`,
`MYSQL_HOST` y `MYSQL_PORT`. Si no existen, usa `root` / `root` en
`127.0.0.1:3306`.

En IntelliJ: Run > Edit Configurations > Environment variables

```
MYSQL_USER=root
MYSQL_PASSWORD=tu_clave
```

## Ejecucion

Ejecutar `Main` en IntelliJ, o por consola:

```
javac -cp "lib/mysql-connector-j-8.4.0.jar" -d out/production/conect1 $(find src -name "*.java")
java -cp "lib/mysql-connector-j-8.4.0.jar;out/production/conect1" Main
```

En Linux o Mac cambiar `;` por `:` en el classpath.

## Cuentas de prueba

| Usuario  | Contrasena | Perfil    | Estudiante |
|----------|------------|-----------|------------|
| ana      | ana123     | ESTUDIANTE| Ana (1)    |
| luis     | luis123    | ESTUDIANTE| Luis (2)   |
| profesor | profe123   | PROFESOR  | -          |

Los ID reales de Ana y Luis se muestran en el menu del profesor.

## Menus

- ESTUDIANTE: 1. Mis notas | 2. Cerrar sesion
- PROFESOR: 1. Estudiantes | 2. Asignaturas | 3. Registrar nota |
  4. Ver notas | 5. Salir

El perfil se obtiene de la base de datos, no se elige por teclado.
El ID del estudiante en "Mis notas" sale de la sesion.

## Resultados de las pruebas

Pruebas ejecutadas con MySQL 8.0.46 y el script `sql/instituto.sql`.

| Prueba | Resultado esperado | Resultado |
|--------|--------------------|-----------|
| Credenciales incorrectas | "Credenciales incorrectas" | OK |
| Profesor registra nota 9.50 a Ana y 8.00 a Luis en POO | "Notas registradas: 1" las dos veces | OK |
| Profesor consulta todas las notas | Ana 9.5 y Luis 8.0 | OK |
| Ana consulta sus notas | Solo "Programacion Orientada a Objetos \| 9.5" | OK |
| Luis consulta sus notas | Solo "Programacion Orientada a Objetos \| 8.0" | OK |
| Nota -1 | "Calificacion incorrecta" | OK |
| Nota 11 | "Calificacion incorrecta" | OK |
| Nota NaN | "Calificacion incorrecta" | OK |
| Nota duplicada para Ana en POO | MySQL rechaza con `Duplicate entry` | OK |
| ID de estudiante inexistente (99) | MySQL rechaza con error de clave foranea | OK |
| Entrada no numerica en ID | "Ingrese un numero valido" y el menu continua | OK |
| Entrada no numerica en nota | "Ingrese un numero valido" y el menu continua | OK |
| Opcion de menu inexistente | "Opcion incorrecta" | OK |
| Cerrar sesion | Permite entrar con ana y luego con luis | OK |
| Persistencia | Las notas siguen en MySQL tras cerrar Java | OK |
