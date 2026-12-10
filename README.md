# MUNDO GAMER

Backend de MUNDO GAMER. El contexto de producto está en [DISCOVERY.md](DISCOVERY.md).

## Requisitos y ejecución

- JDK 17 con `JAVA_HOME` apuntando al JDK.
- Maven Wrapper 3.3.4 con Maven 3.9.11.
- Spring Boot 3.5.14.

Desde la raíz, en PowerShell:

```powershell
.\mvnw.cmd "-Ppostgresql,thymeleaf" verify
java -jar target\mundo-gamer-0.1.0-SNAPSHOT.jar --spring.profiles.active=dev
```

En Linux o macOS, ejecuta `sh ./mvnw -Ppostgresql,thymeleaf verify` y luego `java -jar target/mundo-gamer-0.1.0-SNAPSHOT.jar --spring.profiles.active=dev`.

```powershell
Invoke-RestMethod http://localhost:8080/api/v1/health
Invoke-RestMethod http://localhost:8080/api/v1/games
```

El modo dev arranca con un catálogo vacío. El perfil Spring predeterminado usa PostgreSQL y requiere las variables de entorno descritas en DATABASE.md. El perfil Maven postgresql agrega JDBC y Flyway, y el perfil thymeleaf agrega Thymeleaf. La [documentación de la API](API_DOCUMENTATION.md) describe las respuestas y [DATABASE.md](DATABASE.md) registra el estado de la persistencia.

Consulta [ARCHITECTURE.md](ARCHITECTURE.md) para ver las responsabilidades y las dependencias entre capas.

## Ejecución con PostgreSQL

Con las cinco variables `MG_DB_*` disponibles en el proceso, empaqueta y arranca el JAR con el perfil Spring predeterminado:

```powershell
.\mvnw.cmd "-Dmaven.jar.forceCreation=true" "-Ppostgresql,thymeleaf" verify
java -jar target\mundo-gamer-0.1.0-SNAPSHOT.jar
```

La persistencia V1 se verificó con PostgreSQL 17.12 el 2026-12-07. Queda pendiente comprobar el JAR en ejecución independiente y consultar las rutas por HTTP. Consulta [DATABASE.md](DATABASE.md) y [HANDOFF.md](HANDOFF.md).
