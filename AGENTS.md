# MUNDO GAMER

Aplica la Skill Maestra y el Prompt Maestro v1.3. Consulta [HANDOFF.md](HANDOFF.md) para el estado de la entrega.

Mantén Java 17, Spring Boot 3.5.14 y el monolito modular hexagonal. El dominio y la aplicación deben usar Java estándar. Los adaptadores implementan puertos y los controladores exponen DTO propios. Usa Maven Wrapper y verifica los cambios con `-Ppostgresql,thymeleaf verify`.

Usa datos ficticios exclusivamente en pruebas. Mantén los secretos fuera del repositorio y registra los cambios y resultados comprobados.
