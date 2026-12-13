# instituto-jdbc-login

Sistema academico en consola (Java + JDBC + MySQL) con login por usuario y contrasena,
autorizacion por perfil (ESTUDIANTE / PROFESOR) y registro de calificaciones.

## Requisitos
- JDK 11 o superior, IntelliJ IDEA
- MySQL 8.0.16 o posterior (necesario para las restricciones CHECK)
- MySQL Connector/J

## Instalacion del driver
1. Descargar Connector/J desde https://dev.mysql.com/downloads/connector/j/
2. En IntelliJ: File > Project Structure > Libraries > + > Java y seleccionar el .jar
   (se guarda en `lib/`, que esta excluido por `.gitignore`).

## Base de datos
Ejecutar `sql/instituto.sql` en phpMyAdmin (crea las cuatro tablas en orden de dependencia
y agrega datos ficticios). Si ya tiene las tablas `estudiantes` y `asignaturas` de los talleres
anteriores, omita sus CREATE/INSERT y verifique los ID de Ana y Luis.

## Variables de entorno
En IntelliJ: Run > Edit Configurations > Environment variables:
`MYSQL_USER=<usuario local>;MYSQL_PASSWORD=<clave local>`
No se publican credenciales en el repositorio.

## Ejecucion
Ejecutar `Main` desde IntelliJ. Todo funciona por consola con Scanner.

## Cuentas de prueba (ficticias)
| Usuario  | Contrasena | Perfil     |
|----------|------------|------------|
| ana      | ana123     | ESTUDIANTE |
| luis     | luis123    | ESTUDIANTE |
| profesor | profe123   | PROFESOR   |

## Resultados de las pruebas
| Prueba | Resultado esperado | Resultado |
|--------|--------------------|-----------|
| Credenciales incorrectas | Acceso rechazado | OK |
| Profesor inserta y consulta notas | Ve notas de ambos estudiantes | OK |
| Ana y Luis consultan notas | Cada uno ve solo las suyas | OK |
| Nota -1, 11 o NaN | "Calificacion incorrecta" | OK |
| ID inexistente | MySQL rechaza por clave foranea | OK |
| Nota duplicada | MySQL rechaza la segunda insercion | OK |
| Entrada no numerica | "Ingrese un numero valido", el menu continua | OK |
| Cerrar sesion | Permite ingresar con otro perfil | OK |
| Persistencia | `SELECT * FROM notas;` conserva los datos | OK |
