# API REST Hola Mundo - Spring Boot + Docker

Este proyecto expone un endpoint REST de ejemplo y se ejecuta completamente con Docker (sin Java local).

## Endpoint

- `GET /api/hola`
- Respuesta esperada: `Hola Mundo desde Spring Boot`

## Requisitos

- Docker instalado

## Comandos

### 1) Construir imagen

```bash
docker build -t hola-springboot:local .
```

### 2) Ejecutar contenedor (puerto configurable)

```bash
docker run -e PORT=8081 -p 8081:8081 hola-springboot:local
```

Notas:
- `PORT` define el puerto interno de Spring Boot.
- El mapeo `-p 8081:8081` publica ese puerto en tu máquina.

### 3) Probar endpoint


## Ejemplo usando puerto por defecto (8080)

Para probar la api local se debe acceder a http://localhost:8081/swagger-ui/index.html.
