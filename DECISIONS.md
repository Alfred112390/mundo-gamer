# Decisiones del catálogo

- Usar el slug como identificador público y ordenar el listado por ese campo.
- Exponer únicamente las consultas de lectura del catálogo curado. El puerto de salida representa juegos elegibles para exposición pública.
- El catálogo público parte vacío hasta disponer de una fuente de juegos aprobados. El adaptador vacío permite ejecutar en `dev` o `test` sin conexión PostgreSQL. Los datos simulados viven en las pruebas.
- Exponer fichas mediante un DTO REST y limitar el acceso público a las rutas GET autorizadas.
