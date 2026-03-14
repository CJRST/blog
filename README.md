# Blog Backend (Spring Boot)

## Tech Stack
- Java 21
- Spring Boot 3.x
- Spring Security + JWT
- Spring Data JPA + Flyway
- PostgreSQL + Redis
- MinIO (S3 compatible)

## Internal API Prefix
- All service endpoints use `/ST/V1`
- Nginx rewrites external `/CJR/V1/*` to internal `/ST/V1/*`

## Quick Start (Local)
1. Start infra with Docker Compose (from `docker/`):
   - `docker compose up -d db redis minio`
2. Run backend:
   - `mvn spring-boot:run`

## Default Admin
- username: `admin`
- password: `password`

## Full Stack Deploy
- Use `docker/docker-compose.yml` to start `db + redis + minio + api + web + nginx`.
