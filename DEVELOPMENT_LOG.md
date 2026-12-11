# Bitácora de desarrollo

## 2026-12-07 · Catálogo

Se añadió el dominio, los casos de uso de lectura, los puertos, las rutas REST públicas y el adaptador vacío. Se verificó con Java 17.0.17 y Spring Boot 3.5.14.

| Ejecución offline con Maven Wrapper | Resultado |
| --- | --- |
| `verify` con la caché del proyecto | BUILD SUCCESS |
| `-Ppostgresql,thymeleaf verify` con la caché local del usuario | BUILD SUCCESS |

Cada ejecución pasó 23 pruebas, con cero fallos, errores u omisiones. Se ejecutaron 14 pruebas unitarias, 6 pruebas de integración HTTP del catálogo y 3 pruebas de integración de salud. Los informes están en `target/surefire-reports`. Con el perfil `thymeleaf` se observó el aviso de ausencia de plantillas. Esta entrega expone una API REST.

El intento con Maven Central desde la caché del proyecto falló por acceso de red. La ejecución final usó la caché del usuario y forzó la regeneración del JAR al cambiar de perfiles. La inspección del JAR confirmó el controlador, postgresql-42.7.10.jar y thymeleaf-3.1.5.RELEASE.jar.

```powershell
$catalogMavenCache = Join-Path $env:USERPROFILE '.m2\repository'
.\mvnw.cmd -o "-Dmaven.repo.local=$catalogMavenCache" "-Dmaven.jar.forceCreation=true" "-Ppostgresql,thymeleaf" verify
```

## 2026-12-07 · Persistencia PostgreSQL del catálogo

Se incorporaron la entidad y el repositorio JPA, el adaptador del puerto `GameCatalog`, Flyway y la migración V1. La aplicación usa roles separados para las migraciones y las consultas. Hibernate valida el esquema.

| Ejecución | Resultado |
| --- | --- |
| `verify` offline con la caché del proyecto | BUILD SUCCESS con 26 pruebas aprobadas y 2 omitidas, sin fallos ni errores. |
| `-Ppostgresql,thymeleaf verify` offline | Bloqueado al resolver `org.flywaydb:flyway-database-postgresql:11.7.2`. El artefacto falta en la caché y la sesión no pudo acceder a Maven Central. |

Las 23 pruebas anteriores y las tres pruebas unitarias nuevas del adaptador pasaron. Las dos pruebas con PostgreSQL se omitieron porque el proceso no recibió `MG_DB_URL`. Se observó un listener en `127.0.0.1:5432`. En ese intento quedaron sin verificar V1 y las operaciones contra PostgreSQL.

## 2026-12-07 · Cierre de persistencia PostgreSQL V1

Ejecución confirmada de Maven Wrapper con `-Ppostgresql,thymeleaf verify`: **BUILD SUCCESS**. Resultado exacto: 28 pruebas aprobadas, 0 fallos, 0 errores y 0 omitidas. Se informó la generación correcta del JAR al finalizar el build.

| Suite de persistencia | Aprobadas | Fallos | Errores | Omitidas |
| --- | ---: | ---: | ---: | ---: |
| `PostgresqlGameCatalogIntegrationTest` | 2 | 0 | 0 | 0 |
| `PostgresqlGameCatalogTest` | 3 | 0 | 0 | 0 |

Los informes locales de Surefire corroboran los conteos, la conexión a PostgreSQL 17.12 y la inicialización de JPA con Hibernate. Las pruebas de integración verificaron V1, el listado, la búsqueda y una escritura y lectura con rollback.

En la revisión inicial del cierre se encontró un JAR anterior a los informes, sin las bibliotecas de los perfiles. La comprobación posterior quedó registrada a continuación.

## 2026-12-07 · Comprobación HTTP del JAR independiente

La comprobación HTTP reportada para esta entrega corresponde al JAR ejecutado con `java -jar`, fuera de Maven, con PostgreSQL 17.12 conectado. La inspección documental del JAR actual en `target` confirmó que incluye el driver PostgreSQL, Flyway, Thymeleaf y la migración V1.

| Solicitud | Estado HTTP | Cuerpo |
| --- | --- | --- |
| `GET /api/v1/health` | 200 | `{"status":"UP"}` |
| `GET /api/v1/games` | 200 | `[]` |

El listado confirma que el catálogo público estaba vacío en la instancia consultada. El siguiente incremento recomendado es incorporar la primera ficha propia o autorizada cuando se disponga de sus datos aprobados. Los criterios de comprobación están en [HANDOFF.md](HANDOFF.md).

## 2026-12-08 · Primer incremento web

Se incorporaron las vistas Thymeleaf de inicio, catálogo y ficha por slug, con navegación compartida y CSS adaptable. El controlador MVC reutiliza `QueryCatalog` y renderiza los errores 400 y 404 en HTML. El texto del catálogo se renderiza con `th:text`. Spring Security permite los GET de las vistas y su hoja de estilos. Las nueve pruebas REST existentes pasaron.

| Verificación | Resultado |
| --- | --- |
| Maven Wrapper con `-Ppostgresql,thymeleaf verify` y caché escribible | 34 aprobadas, 2 omitidas, 0 fallos y 0 errores. El empaquetado estándar falló en Windows al renombrar el JAR a `.jar.original`. |
| Maven Wrapper con ambos perfiles y `target/web-verify-pom.xml` | `BUILD SUCCESS` con 34 aprobadas, 2 omitidas, 0 fallos y 0 errores. El POM temporal generó `target/web-verify/mundo-gamer-0.1.0-SNAPSHOT-web.jar` con un clasificador. |
| JAR ejecutable con perfil Spring `dev` | Inicio y listado respondieron 200 con HTML en UTF-8. La ficha ausente y el slug inválido devolvieron 404 y 400 con HTML. El CSS respondió 200 con `text/css`. Salud y listado REST devolvieron 200, y el detalle REST conservó 400 con `application/problem+json` para slug inválido y 404 para slug ausente. |

Las ocho pruebas web usaron el perfil Spring `test` y un catálogo simulado en memoria, incluida la ficha de 2048. Se omitieron las dos pruebas de `PostgresqlGameCatalogIntegrationTest` al retirar `MG_DB_URL` del proceso de Maven. La verificación se ejecutó sin conexión a PostgreSQL y sin escrituras en la base de desarrollo.

## 2026-12-10 · DIVIS A — Fusión 2048

La ficha Thymeleaf monta el juego únicamente para el slug `2048`. El módulo JavaScript nativo implementa tablero 4 × 4, generación de fichas, movimientos en cuatro direcciones, fusión única por ficha y turno, puntuación, pausa al llegar a 2048, opción de continuar, derrota y reinicio. La interfaz usa CSS propio y admite flechas con el tablero enfocado, deslizamientos y botones.

| Verificación | Resultado |
| --- | --- |
| Maven Wrapper offline, caché escribible en `target/maven-verify-cache`, ambos perfiles y empaquetado estándar | `BUILD SUCCESS`. 36 aprobadas, 0 fallos, 0 errores y 2 omitidas de PostgreSQL por ausencia de `MG_DB_URL`. MockMvc comprobó el listado, las fichas, la carga condicional del juego y el tipo MIME del módulo. |
| `node --test src/test/js/fusion-2048.test.mjs` | 10 aprobadas. Cubren las cuatro direcciones, fusiones, puntuación, generación, movimientos sin cambio, victoria, continuación, derrota y estado inicial de una nueva partida. |
| Chrome headless con el fragmento de la ficha y el CSS y el módulo del proyecto | En escritorio a 1280 × 900 se comprobaron 16 celdas, movimiento por teclado, puntuación y reinicio. En móvil emulado a 390 × 844 se comprobaron ajuste horizontal, deslizamiento táctil y botones. El renderizado Thymeleaf se comprobó con MockMvc. |

La publicación de la ficha en PostgreSQL y la comprobación en un móvil físico quedan pendientes. La verificación usó datos ficticios exclusivamente en pruebas.
