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

La clase `conexiones.conectorMySQL` lee `MYSQL_USER` y `MYSQL_PASSWORD`.
Si no existen, usa `root` / `root`.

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

Estas pruebas estan escritas segun el PDF. Las del menu se ejecutaron sin
base de datos solo para comprobar que los errores no cierran la aplicacion.
Las demas no se ejecutaron porque no habia acceso a MySQL en el equipo.

| Prueba | Resultado esperado | Estado |
|--------|--------------------|--------|
| Credenciales incorrectas | "Credenciales incorrectas" | No ejecutada |
| Profesor registra y consulta notas de Ana y Luis | Las dos notas se muestran | No ejecutada |
| Ana consulta sus notas | Solo sus notas, la de Luis no aparece | No ejecutada |
| Nota -1 o 11 | "Calificacion incorrecta" | No ejecutada |
| Nota NaN | "Calificacion incorrecta" | No ejecutada |
| ID inexistente | MySQL rechaza por clave foranea | No ejecutada |
| Nota duplicada | MySQL rechaza la segunda insercion | No ejecutada |
| Entrada no numerica | "Ingrese un numero valido" y el menu continua | No ejecutada |
| Cerrar sesion | Permite entrar con otro perfil | No ejecutada |
| Persistencia | Las notas siguen tras reiniciar | No ejecutada |
| Error de base de datos | El menu continua | OK |
| Salir con la opcion 2 | La aplicacion termina | OK |
