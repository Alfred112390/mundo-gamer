# Base de datos del catálogo

El perfil Maven `postgresql` empaqueta PostgreSQL JDBC, Flyway y su módulo PostgreSQL. El perfil Spring `postgresql` se activa por defecto y conecta el catálogo a la base PostgreSQL 17 `mundo_gamer`. Para arrancar Spring sin base de datos, selecciona explícitamente el perfil `dev`. Las pruebas HTTP existentes usan `test`.

## Configuración externa

| Variable de entorno | Uso |
| --- | --- |
| `MG_DB_URL` | URL JDBC compartida por Flyway y el DataSource. Para el contenedor local corresponde a `jdbc:postgresql://127.0.0.1:5432/mundo_gamer`. |
| `MG_DB_RUNTIME_USERNAME` | Usuario de la aplicación, `mundo_gamer_runtime`. |
| `MG_DB_RUNTIME_PASSWORD` | Contraseña del usuario de la aplicación. |
| `MG_DB_MIGRATOR_USERNAME` | Usuario de Flyway, `mundo_gamer_migrator`. |
| `MG_DB_MIGRATOR_PASSWORD` | Contraseña del usuario de Flyway. |

Proporciona las variables al proceso por un mecanismo externo al repositorio. Ambos roles requieren acceso a la base. El migrador necesita `USAGE` y `CREATE` en el esquema `public` para crear y mantener la tabla y el historial de Flyway.

## Migración V1

`V1__create_catalog_games.sql` crea `public.catalog_games`, con el slug como clave primaria y título y descripción obligatorios. Concede al rol `mundo_gamer_runtime` acceso al esquema y lectura sobre la tabla. Flyway aplica las migraciones y Hibernate valida el esquema con `ddl-auto=validate`. La migración carece de datos iniciales.

## Verificación

El 2026-12-07, Maven Wrapper terminó con `BUILD SUCCESS` con los perfiles `postgresql,thymeleaf`. Pasaron 28 pruebas, con 0 fallos, 0 errores y 0 omitidas. Las dos pruebas de integración confirmaron la conexión a PostgreSQL 17.12, la inicialización de JPA, la migración V1 y las operaciones de persistencia.

```powershell
.\mvnw.cmd "-Dmaven.jar.forceCreation=true" "-Ppostgresql,thymeleaf" verify
java -jar target\mundo-gamer-0.1.0-SNAPSHOT.jar
```

Con `MG_DB_URL` presente, Maven ejecuta también `PostgresqlGameCatalogIntegrationTest`. La prueba requiere las cinco variables y una base autorizada para aplicar migraciones. Comprueba V1 en el historial, confirma los roles de ambas conexiones, prueba listado y búsqueda mediante JPA e inserta y lee una fila en una transacción del migrador. La transacción se revierte incluso si falla una aserción. Sin `MG_DB_URL`, se omite esta clase de integración.

El 2026-12-07 se confirmó el arranque del JAR fuera de Maven con PostgreSQL 17.12 conectado. Las consultas HTTP de salud y listado devolvieron 200. El listado devolvió `[]` en la instancia consultada. Consulta el [traspaso](HANDOFF.md) para el detalle de la comprobación.
