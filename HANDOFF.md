# Traspaso

La persistencia V1 del catálogo de lectura quedó verificada el 2026-12-07 con PostgreSQL 17.12. Maven Wrapper terminó con `BUILD SUCCESS` con los perfiles `postgresql,thymeleaf`: 28 pruebas aprobadas, 0 fallos, 0 errores y 0 omitidas. Git no detectó un repositorio en esta copia de trabajo, por lo que la rama y el último commit siguen sin verificar.

## Validación del JAR como proceso independiente

El 2026-12-07 se confirmó el arranque mediante `java -jar` fuera de Maven, con conexión a PostgreSQL 17.12. La inspección del JAR actual en `target` confirmó el driver PostgreSQL, Flyway, Thymeleaf y la migración V1.

| Solicitud al proceso independiente | Resultado confirmado |
| --- | --- |
| `GET /api/v1/health` | HTTP 200, `{"status":"UP"}` |
| `GET /api/v1/games` | HTTP 200, `[]` |

El catálogo público estaba vacío en la instancia verificada. Queda por comprobar contra el JAR el HTTP 404 para un slug válido ausente y el HTTP 400 con `application/problem+json` para uno inválido. Ambos casos tienen cobertura automatizada.

## Próximo incremento del catálogo

Publicar la primera ficha de un juego propio o autorizado cuando exista una fuente aprobada con slug, título y descripción. Los requisitos y la hoja de ruta respaldan este incremento. El alcance previsto es una carga de datos controlada en la tabla existente con un rol autorizado para escritura. El rol de ejecución conserva el acceso de lectura. V1 y los GET actuales admiten los tres campos, por lo que se prevén cero archivos Java nuevos o modificados y cero cambios de esquema.

Antes de la carga, verificar la autorización de publicación, la base de destino, los permisos de escritura y la disponibilidad del slug. Resolver cualquier colisión antes de publicar para evitar reemplazar otra ficha. Después, comprobar en el JAR conectado a PostgreSQL que el listado incluye la ficha y conserva el orden por slug y que el detalle devuelve HTTP 200 con los tres campos aprobados. Ejecutar Maven Wrapper con `-Ppostgresql,thymeleaf verify` y la configuración autorizada para incluir las dos pruebas PostgreSQL.

[Contrato HTTP](API_DOCUMENTATION.md) · [Configuración de persistencia](DATABASE.md) · [Resultados del build](DEVELOPMENT_LOG.md)
