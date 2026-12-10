# API del catálogo

| Solicitud pública | Respuesta |
| --- | --- |
| `GET /api/v1/games` | `200 OK` con un arreglo JSON ordenado por slug ascendente. El catálogo vacío devuelve `[]`. |
| `GET /api/v1/games/{slug}` | `200 OK` con la ficha o `404 Not Found` si el slug válido no existe. |
| `GET /api/v1/games/{slug}` con slug inválido | `400 Bad Request` con `application/problem+json`. |

Cada ficha contiene `slug`, `title` y `description` como cadenas. El slug admite letras ASCII minúsculas y dígitos en segmentos separados por un guion simple. El título y la descripción requieren texto.
