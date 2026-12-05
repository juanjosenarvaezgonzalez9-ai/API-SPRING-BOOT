# API Spring Boot - Gestión Académica

Proyecto de arquitectura por capas con cliente web (`front-end`), backend en **Java + Spring Boot** (`crud/`) y base de datos **PostgreSQL** en Docker.

## Estructura del proyecto

- `docker-compose.yml`: levanta PostgreSQL 16 con volumen persistente.
- `.env.example`: plantilla con las variables de conexión (`DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`).
- `crud/`: proyecto Spring Boot dividido en `model`, `repository`, `service`, `controller`, `dto`, `config` y `exception`.
- `front-end/`: cliente web en HTML, CSS y JavaScript que consume la API usando `fetch`.

## Requisitos

- Docker y Docker Compose
- Java 17 o superior
- Navegador web (o Live Server / Python para servir el front-end)

## 1. Configurar variables de entorno

Copia `.env.example` a `.env` en la raíz del proyecto:

**Windows (PowerShell):**
```powershell
Copy-Item .env.example .env
```

**Linux / macOS:**
```bash
cp .env.example .env
```

Edita `.env` con tus datos locales:
```env
DB_HOST=localhost
DB_PORT=5434
DB_NAME=sena_academica_db
DB_USER=sena_user
DB_PASSWORD=sena_pass_2026
```

## 2. Levantar PostgreSQL en Docker

Desde la raíz del proyecto:
```bash
docker compose up -d
docker ps
```

El contenedor `postgres_sena_crud` quedará escuchando en el puerto indicado en `DB_PORT` (por defecto `5434`).

## 3. Ejecutar el backend (Spring Boot)

**Windows:**
```powershell
cd crud
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
cd crud
chmod +x mvnw
./mvnw spring-boot:run
```

La API queda corriendo en `http://localhost:8080`. Puedes probar el health check en:
```bash
curl http://localhost:8080/health
```

## 4. Abrir el cliente web

- Abre directamente `front-end/index.html` en tu navegador, o
- Usa **Live Server** en VS Code, o
- Levanta un servidor local:
  ```bash
  cd front-end
  python -m http.server 5500
  ```
  y entra a `http://localhost:5500`.

## Endpoints disponibles

- `GET /health` — Estado del servidor y conexión con PostgreSQL
- `GET /api/aprendices` — Listar aprendices
- `GET /api/aprendices/{id}` — Consultar aprendiz por ID
- `GET /api/aprendices/buscar?texto=...` — Búsqueda personalizada (`@Query`) por nombre, apellido o documento
- `POST /api/aprendices` — Crear aprendiz
- `PUT /api/aprendices/{id}` — Actualizar aprendiz
- `DELETE /api/aprendices/{id}` — Eliminar aprendiz
- `GET /api/programas` — Listar programas
- `GET /api/programas/{id}` — Consultar programa por ID
- `GET /api/programas/buscar?texto=...` — Buscar programas por nombre, código o nivel
- `POST /api/programas` — Crear programa
- `PUT /api/programas/{id}` — Actualizar programa
- `DELETE /api/programas/{id}` — Eliminar programa

## Consultar tablas en PostgreSQL

```bash
docker exec -it postgres_sena_crud psql -U sena_user -d sena_academica_db -c "SELECT * FROM aprendices;"
docker exec -it postgres_sena_crud psql -U sena_user -d sena_academica_db -c "SELECT * FROM programas;"
```
