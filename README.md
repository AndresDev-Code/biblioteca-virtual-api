# Biblioteca Virtual API

Backend REST desarrollado como proyecto académico del SENA para gestionar libros, usuarios, préstamos y devoluciones.

## Tecnologías

- Java 21.
- Spring Boot 4.1.2.
- Spring Web MVC.
- Spring Data JPA.
- Jakarta Validation.
- PostgreSQL 18.
- Maven y Maven Wrapper.
- Swagger/OpenAPI con springdoc.
- Git y GitHub.

## Funcionalidades

- Crear, consultar, actualizar y eliminar libros.
- Crear, consultar, actualizar y eliminar usuarios.
- Registrar préstamos y devoluciones.
- Consultar el historial de préstamos.
- Validar los datos recibidos.
- Mostrar errores mediante respuestas HTTP.
- Documentar y probar los endpoints con Swagger.

## Reglas principales

- El correo de un usuario no puede repetirse, ignorando mayúsculas y espacios en los extremos.
- El ISBN no puede repetirse cuando está registrado.
- Un libro solo puede tener un préstamo activo.
- Solo los usuarios activos pueden recibir nuevos préstamos.
- Un usuario con préstamos activos no puede desactivarse.
- No se pueden eliminar libros ni usuarios asociados a préstamos, incluidos los devueltos.
- Un préstamo devuelto no puede devolverse nuevamente.
- La disponibilidad del libro se calcula a partir de sus préstamos activos.

Los roles registrados son ESTUDIANTE, BIBLIOTECARIO y ADMINISTRADOR.
Actualmente son datos del usuario: no implementan permisos de acceso.

## Organización del código

El paquete principal es:

`com.bibliotecavirtual.bibliotecavirtualapi`

| Paquete | Responsabilidad |
| --- | --- |
| controller | Recibir peticiones HTTP y devolver respuestas |
| service | Aplicar las reglas del negocio |
| repository | Acceder a PostgreSQL mediante JPA |
| entity | Representar las tablas |
| dto | Definir los datos de entrada y salida |
| exception | Manejar errores |
| config | Configurar la aplicación, incluido CORS |

## Requisitos

- JDK 21.
- PostgreSQL 18 y sus herramientas de consola.
- Git.
- Conexión a internet para descargar dependencias.

Los comandos siguientes están preparados para PowerShell en Windows.
Ajusta la ruta de PostgreSQL si tu instalación está en otra ubicación.

## 1. Descargar el proyecto

```powershell
git clone https://github.com/AndresDev-Code/biblioteca-virtual-api.git
cd biblioteca-virtual-api
```

## 2. Preparar PostgreSQL en una instalación nueva

Estos comandos son únicamente para una instalación nueva.
No importes el script sobre la base existente que ya contiene las tablas.

Crea la base de datos:

```powershell
& "C:\Program Files\PostgreSQL\18\bin\createdb.exe" -h localhost -p 5432 -U postgres biblioteca_virtual
```

Importa la estructura:

```powershell
& "C:\Program Files\PostgreSQL\18\bin\psql.exe" -h localhost -p 5432 -U postgres -d biblioteca_virtual -v ON_ERROR_STOP=1 --single-transaction -f ".\database\schema.sql"
```

Las herramientas solicitarán la contraseña de PostgreSQL cuando corresponda.

El archivo `database/schema.sql` contiene tablas, secuencias, restricciones,
índices y la vista `vista_prestamos`. No incluye registros de ejemplo.

La base recién creada estará vacía. Puedes registrar usuarios y libros
mediante Swagger antes de crear préstamos.

## 3. Configurar la conexión

En `src/main/resources/application.properties` se utiliza:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/biblioteca_virtual
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}
```

Ajusta la URL y el usuario si tu instalación utiliza otros valores.

La contraseña se proporciona mediante la variable de entorno `DB_PASSWORD`.
No debe escribirse directamente en el repositorio.

Para introducirla en PowerShell sin mostrarla en pantalla:

```powershell
$claveBiblioteca = Read-Host "Contraseña de PostgreSQL" -AsSecureString
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", $claveBiblioteca).Password
Remove-Variable claveBiblioteca
```

La variable queda disponible para los procesos iniciados desde esa terminal.

Si ejecutas desde IntelliJ IDEA, configura `DB_PASSWORD` en las variables
de entorno de la configuración de ejecución.

Hibernate utiliza `ddl-auto=validate`: comprueba la estructura existente,
pero no crea ni modifica las tablas automáticamente.

## 4. Ejecutar

Desde la misma terminal donde configuraste `DB_PASSWORD`:

```powershell
.\mvnw.cmd spring-boot:run
```

La API se inicia en:

`http://localhost:8080`

Para detenerla desde la terminal, presiona Ctrl+C.

## Documentación Swagger

Con el backend ejecutándose:

- Interfaz: http://localhost:8080/swagger-ui.html
- Documento OpenAPI: http://localhost:8080/v3/api-docs

Para consultar datos, abre un endpoint GET, pulsa `Try it out` y luego `Execute`.

## Endpoints

| Método | Ruta | Operación |
| --- | --- | --- |
| GET | `/api/libros` | Listar libros |
| GET | `/api/libros/{id}` | Consultar libro |
| POST | `/api/libros` | Crear libro |
| PUT | `/api/libros/{id}` | Actualizar libro |
| DELETE | `/api/libros/{id}` | Eliminar libro |
| GET | `/api/usuarios` | Listar usuarios |
| GET | `/api/usuarios/{id}` | Consultar usuario |
| POST | `/api/usuarios` | Crear usuario |
| PUT | `/api/usuarios/{id}` | Actualizar usuario |
| DELETE | `/api/usuarios/{id}` | Eliminar usuario |
| GET | `/api/prestamos` | Listar préstamos |
| GET | `/api/prestamos/{id}` | Consultar préstamo |
| POST | `/api/prestamos` | Registrar préstamo |
| PUT | `/api/prestamos/{id}/devolucion` | Registrar devolución |

La devolución se solicita sin cuerpo JSON.
Los préstamos se conservan como historial; no existe un endpoint para eliminarlos.

## Respuestas HTTP

| Código | Significado |
| --- | --- |
| 200 | Consulta o actualización correcta |
| 201 | Registro creado |
| 204 | Eliminación correcta, sin cuerpo de respuesta |
| 400 | Datos inválidos |
| 404 | Registro inexistente |
| 409 | Conflicto con una regla de negocio o restricción de datos |

## Frontend

El frontend está desarrollado por separado con HTML, CSS, JavaScript y Bootstrap.
Este repositorio contiene el backend.

La configuración CORS permite estos orígenes de desarrollo:

- `http://127.0.0.1:5500`
- `http://localhost:5500`

El frontend consume la API en `http://localhost:8080/api`.

## Verificaciones realizadas

Se realizaron pruebas manuales con Postman, Swagger y el frontend:

- CRUD de libros y usuarios.
- Validación de campos y correos.
- Rechazo de correos e ISBN duplicados.
- Protección de registros asociados a préstamos.
- Registro de préstamos y devoluciones.
- Actualización de disponibilidad de libros.
- Consulta del resumen del Dashboard.

Estas comprobaciones no equivalen a una suite completa de pruebas automatizadas.

## Alcance actual

La API todavía no implementa autenticación ni autorización.
El login y el perfil del frontend son demostrativos.

Publicar el código en GitHub no despliega el servidor:
para utilizar la aplicación deben ejecutarse PostgreSQL y el backend.

## Autor

Andrés — [AndresDev-Code](https://github.com/AndresDev-Code)

Proyecto académico del programa Tecnólogo en Análisis y Desarrollo de Software del SENA.