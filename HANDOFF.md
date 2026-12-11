# Traspaso

## Estado al 2026-12-10

DIVIS A — Fusión 2048 se integra en la ficha Thymeleaf existente `/juegos/2048` cuando el catálogo devuelve ese slug. El módulo JavaScript gestiona el tablero 4 × 4, los movimientos y fusiones, la puntuación, la victoria, la derrota y el reinicio. La partida se juega con flechas en el tablero enfocado, deslizamientos o botones. Las reglas se verificaron con Node y la integración con MockMvc. Chrome comprobó teclado y reinicio en escritorio y controles táctiles y ajuste del tablero con un móvil emulado. La [bitácora](DEVELOPMENT_LOG.md) detalla el alcance y los resultados.

Maven Wrapper completó `-Ppostgresql,thymeleaf verify` con 36 pruebas aprobadas y 2 omitidas de PostgreSQL por ausencia de `MG_DB_URL`. Las 10 pruebas JavaScript pasaron. La ficha se usó como dato de prueba durante esta entrega. Sigue pendiente la carga de sus datos aprobados en una base autorizada y la comprobación del recorrido desde el catálogo en esa instancia. Los cambios están sin commit ni push sobre `main`, cuyo commit de partida es `2b521a8`.

La persistencia V1 del catálogo de lectura quedó verificada históricamente el 2026-12-07 con PostgreSQL 17.12. Esa ejecución de Maven Wrapper registró 28 pruebas aprobadas, 0 fallos, 0 errores y 0 omitidas.

## Validación del JAR como proceso independiente

El 2026-12-07 se confirmó el arranque mediante `java -jar` fuera de Maven, con conexión a PostgreSQL 17.12. La inspección del JAR actual en `target` confirmó el driver PostgreSQL, Flyway, Thymeleaf y la migración V1.

| Solicitud al proceso independiente | Resultado confirmado |
| --- | --- |
| `GET /api/v1/health` | HTTP 200, `{"status":"UP"}` |
| `GET /api/v1/games` | HTTP 200, `[]` |

El catálogo público estaba vacío en la instancia verificada. Queda por comprobar contra el JAR el HTTP 404 para un slug válido ausente y el HTTP 400 con `application/problem+json` para uno inválido. Ambos casos tienen cobertura automatizada.

## Publicación de la ficha

Publicar la ficha de DIVIS A — Fusión 2048 con slug `2048` cuando se aprueben su título y descripción para el catálogo. La carga de datos se realiza en la tabla existente con un rol autorizado para escritura. El rol de ejecución conserva el acceso de lectura.

Antes de la carga, verificar la autorización de publicación, la base de destino, los permisos de escritura y la disponibilidad del slug. Resolver cualquier colisión antes de publicar para evitar reemplazar otra ficha. Después, comprobar en el JAR conectado a PostgreSQL que el listado incluye la ficha y conserva el orden por slug y que el detalle devuelve HTTP 200 con los tres campos aprobados. Ejecutar Maven Wrapper con `-Ppostgresql,thymeleaf verify` y la configuración autorizada para incluir las dos pruebas PostgreSQL.

[Contrato HTTP](API_DOCUMENTATION.md) · [Configuración de persistencia](DATABASE.md) · [Resultados del build](DEVELOPMENT_LOG.md)
