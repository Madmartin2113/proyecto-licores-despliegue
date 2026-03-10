# Sistema de Licores y Presentaciones (Envase)

Backend reactivo con Spring WebFlux + R2DBC, arquitectura hexagonal, seguridad JWT y control de acceso por roles.

## Requisitos del parcial cubiertos

- Auth Service con JWT (`/api/auth/login`).
- Servicio A: CRUD reactivo de `Presentaciones`.
- Servicio B: CRUD reactivo de `Licores`.
- Manejo de errores con JSON consistente.
- Seguridad por roles:
  - `ADMIN`: acceso total.
  - `USER`: solo lectura (`GET`).
- Programacion no bloqueante (Mono/Flux).
- Persistencia R2DBC con pool de conexiones.
- Docker Compose con MySQL + PostgreSQL (doble motor).

## Credenciales demo

- `admin / admin123` (CRUD completo)
- `user / user123` (solo lectura)

## Ejecucion local

1. Levantar bases:
```bash
docker compose up -d postgres mysql
```

2. Ejecutar API con PostgreSQL:
```bash
./mvnw spring-boot:run
```

3. Ejecutar API con MySQL:
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Login y uso de token

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

Usar `accessToken` en:
`Authorization: Bearer <token>`

## Endpoints

- `GET/POST/PUT/DELETE /api/presentaciones`
- `GET/POST/PUT/DELETE /api/licores`

## Health

- `GET /actuator/health`

## Despliegue en Railway

La API ya queda lista para Railway con estas consideraciones:

- Usa `PORT` dinamico con `server.port=${PORT:8080}`.
- Lee credenciales y secretos desde variables de entorno.
- Puede tomar automaticamente `PGHOST`, `PGPORT`, `PGDATABASE`, `PGUSER` y `PGPASSWORD` si conectas PostgreSQL de Railway.
- Expone health check en `/actuator/health`.
- Incluye `Dockerfile`, asi que Railway puede desplegarla directamente como servicio Docker.

### Variables de entorno necesarias

- `SPRING_PROFILES_ACTIVE=postgresql`
- `APP_JWT_SECRET=<secreto-largo-y-seguro>`
- `APP_JWT_EXPIRATION_SECONDS=7200`

Si usas PostgreSQL de Railway, normalmente no necesitas definir `SPRING_R2DBC_URL`, `SPRING_R2DBC_USERNAME` ni `SPRING_R2DBC_PASSWORD`, porque la app puede construir la conexion con:

- `PGHOST`
- `PGPORT`
- `PGDATABASE`
- `PGUSER`
- `PGPASSWORD`

Si prefieres definirla manualmente, usa:

- `SPRING_R2DBC_URL=r2dbc:postgresql://<host>:5432/<database>`
- `SPRING_R2DBC_USERNAME=<usuario>`
- `SPRING_R2DBC_PASSWORD=<password>`

### Paso a paso en Railway

1. Sube este proyecto a GitHub.
2. En Railway crea un proyecto nuevo.
3. Agrega un servicio `PostgreSQL` dentro del proyecto.
4. Agrega un servicio desde GitHub y selecciona este repositorio.
5. Railway detectara el `Dockerfile` y construira la imagen automaticamente.
6. En el servicio de la API agrega estas variables:
   - `SPRING_PROFILES_ACTIVE=postgresql`
   - `APP_JWT_SECRET`: una clave de minimo 32 caracteres
   - `APP_JWT_EXPIRATION_SECONDS=7200`
7. En `Variables`, vincula la base PostgreSQL al servicio de la API para que Railway inyecte `PGHOST`, `PGPORT`, `PGDATABASE`, `PGUSER` y `PGPASSWORD`.
8. Haz deploy.
9. Cuando termine, abre el dominio generado por Railway y prueba:

```bash
curl https://tu-servicio.up.railway.app/actuator/health
curl -X POST https://tu-servicio.up.railway.app/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

### Configuracion manual alternativa en Railway

- Build Command: `./mvnw clean package -DskipTests`
- Start Command: `java -jar target/presentacion-licores-0.0.1-SNAPSHOT.jar`
