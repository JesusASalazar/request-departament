# request-departament :: Manager

> API REST de gestión de pedidos para el sistema **res-book**.  
> Versión actual: `v0.1.0`

---

## ÍNDICE

1. [Introducción al proyecto](#1-introducción-al-proyecto)
2. [Estado actual](#2-estado-actual)
3. [Requisitos previos](#3-requisitos-previos)
4. [Configuración del entorno](#4-configuración-del-entorno)
5. [Local deploy](#5-local-deploy)
6. [Estructura del proyecto](#6-estructura-del-proyecto)

---

## 1. Introducción al proyecto

**request-departament** un sistema de gestión de pedidos diseñado para digitalizar y centralizar la operativa de un restaurante. Cubre tanto la experiencia del cliente externo como las necesidades del personal interno.

---

## 2. Estado actual

- Autenticación mediante JWT con separación de rutas públicas y privadas
- Jerarquía de roles: `ADMIN > EMPLOYEE > CUSTOMER`
- Herencia de entidades `Person` (`CustomerEntity` / `UserEntity`) con estrategia JOINED
- CRUD completo de: usuarios internos, clientes, categorías, productos, restaurantes y pedidos
- Gestión de líneas de pedido con control de stock (lock pesimista)
- Validación de entrada en todos los DTOs de request
- Documentación interactiva con Swagger UI + soporte de token JWT
- Seeder de administrador inicial


---

## 3. Requisitos previos

| Herramienta | Versión | Notas |
|-------------|---------|-------|
| Java | 21 | Requerido por Spring Boot 4 |
| PostgreSQL | Cualquier versión estable | Instancia local o remota |
| Maven | — | Incluido vía Maven Wrapper (`mvnw`) |

No es necesario instalar Maven globalmente. El wrapper incluido gestiona la versión correcta de forma automática.

---

## 4. Configuración del entorno

El proyecto lee la configuración desde `src/main/resources/application.properties`. Las credenciales sensibles **no deben commitearse**; usa variables de entorno o un archivo `.env` con [spring-dotenv](https://github.com/paulschwarz/spring-dotenv) (ya incluido como dependencia).

### Variables requeridas

```env
# Base de datos
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/departament
SPRING_DATASOURCE_USERNAME=tu_usuario
SPRING_DATASOURCE_PASSWORD=tu_contraseña

# JWT
JWT_SECRET=clave_secreta_minimo_64_caracteres
JWT_EXPIRATION_HOURS=5
```

---

## 5. Local deploy

### 5.1 Levantar la base de datos

El proyecto incluye un `compose.yaml` en la raíz que levanta el contenedor de
PostgreSQL. Ejecuta el siguiente comando desde la raíz del proyecto:
```bash
docker compose up -d
```

Verifica que el contenedor está corriendo antes de continuar:
```bash
docker ps
```

### 5.2 Arrancar el servidor

```bash
# Unix / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

El servidor estará disponible en `http://localhost:8080`.

### 5.3 Acceso a Swagger UI

Una vez arrancado, la documentación interactiva está disponible en:

```
http://localhost:8080/swagger-ui.html
```

Para probar endpoints protegidos:

1. Ejecuta `POST /api/v1/auth/login` con las credenciales del seeder
2. Copia el campo `token` de la respuesta
3. Pulsa **Authorize** (candado superior derecho) y pega el token
4. Todos los requests incluirán `Authorization: Bearer <token>` automáticamente

Las credenciales del administrador inicial las genera el seeder al primer arranque. Consulta [`AdminSeeder.kt`](src/main/kotlin/ies/sotero/hernandez/request_departament/infrastructure/persistence/seeder/AdminSeeder.kt) para verlas.

---

## 6. Estructura del proyecto

```
src/main/kotlin/
└── ies/sotero/hernandez/request_departament/
    ├── config/                   # Configuración transversal
    │   └── jwt/                  # Encoder, decoder y conversor JWT
    ├── infrastructure/
    │   ├── auth/                 # Feature de autenticación (login, token)
    │   └── persistence/
    │       ├── mapper/           # Mappers entidad ↔ DTO
    │       ├── model/            # Entidades JPA
    │       ├── repository/       # Repositorios Spring Data
    │       ├── seeder/           # Datos iniciales
    │       └── service/          ← movido a infrastructure/service/
    ├── service/                  # Servicios de negocio
    ├── shared/                   # Enumerados compartidos (Role)
    └── web/
        ├── controllers/          # Controladores REST
        └── dto/                  # DTOs por dominio
```

Para la descripción técnica en profundidad de cada capa y las decisiones de diseño, consulta [DEV.md](src/DEV.md).

