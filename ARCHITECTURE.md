# Arquitectura de MUNDO GAMER

Un proyecto Maven produce un JAR ejecutable. La aplicación se organiza como un monolito modular con arquitectura hexagonal, según la v1.3.

## Catálogo

| Componente | Responsabilidad |
| --- | --- |
| `catalog.domain.Game` | Representa una ficha inmutable y valida el slug, el título y la descripción. |
| `catalog.application.port.in.QueryCatalog` | Define las consultas de listado y ficha por slug. |
| `catalog.application.CatalogService` | Implementa las consultas, ordena el listado y valida el slug antes de consultar el repositorio. |
| `catalog.application.port.out.GameCatalog` | Define el acceso de lectura a juegos curados para exposición pública. |
| `catalog.infrastructure.persistence.PostgresqlGameCatalog` | Implementa el puerto de salida mediante Spring Data JPA y convierte filas a `Game`. |
| `catalog.infrastructure.persistence.GameEntity` y `GameJpaRepository` | Mapean `public.catalog_games` y permiten leer por clave primaria o listar las filas. |
| `catalog.infrastructure.persistence.EmptyGameCatalog` | Proporciona un catálogo vacío en `dev` o `test` cuando el perfil `postgresql` está inactivo. |
| `catalog.infrastructure.http.GameController` | Adapta las solicitudes HTTP y convierte cada ficha a un DTO JSON. |
| `catalog.infrastructure.http.CatalogExceptionHandler` | Traduce los slugs inválidos de `GameController` a HTTP 400 con `application/problem+json`. |
| `catalog.infrastructure.web.CatalogPageController` | Sirve inicio, listado y ficha en HTML. Invoca `QueryCatalog`, mapea los juegos a su DTO web y renderiza los errores 400 y 404 en una vista local. |
| `catalog.infrastructure.CatalogConfiguration` | Conecta el caso de uso con el adaptador habilitado. |

La dependencia va desde infraestructura hacia aplicación y dominio. El dominio y la aplicación usan Java estándar. El perfil Spring `postgresql` activa el adaptador JPA. Flyway aplica la migración con el rol migrador antes de que Hibernate valide el esquema. Las consultas de la aplicación usan el DataSource del rol de ejecución. Consulta [DATABASE.md](DATABASE.md) para la configuración y los permisos.

## Infraestructura compartida

`MundoGamerApplication` arranca Spring Boot. `HealthController` informa que el proceso atiende peticiones. `SecurityConfiguration` habilita los GET públicos de salud, catálogo REST, `/`, `/juegos`, `/juegos/{slug}` y `/css/catalog.css`. Conserva CSRF y aplica denegación por defecto. En `dev` y `test` se difiere la autoconfiguración JDBC.

El perfil Maven `thymeleaf` empaqueta el motor de vistas. Las plantillas de `src/main/resources/templates` renderizan texto del catálogo con `th:text` y comparten la navegación. El CSS adaptable se sirve desde `src/main/resources/static/css/catalog.css`.
