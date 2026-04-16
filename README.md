# Auth Service — Keycloak + Spring Security

OAuth2/OIDC resource server with Keycloak as the authorization server. Role-based access control (RBAC) with JWT token validation.

## Tech Stack
Java 17 | Spring Boot 3.2 | Spring Security | OAuth2 Resource Server | Keycloak | PostgreSQL | Docker

## Architecture
```
Client → Bearer JWT → Spring SecurityFilterChain → JwtDecoder (Keycloak JWKS)
                                                  → @PreAuthorize role check
                                                  → Controller (ADMIN / DOCTOR / PATIENT)
```

## Roles
| Role | Access |
|------|--------|
| `ADMIN` | List all users, update roles |
| `DOCTOR` | Doctor dashboard |
| `PATIENT` | Own profile only |

## Quick Start
```bash
git clone https://github.com/althafshaik13/auth-service
cd auth-service
docker-compose up -d   # starts Keycloak + Postgres + App
```

### Keycloak Setup (one-time)
1. Open http://localhost:8080 → admin/admin
2. Create realm: `demo-realm`
3. Create client: `demo-client` (confidential, standard flow)
4. Create roles: `ADMIN`, `DOCTOR`, `PATIENT`
5. Create test users and assign roles

## API Endpoints
| Method | Endpoint | Required Role |
|--------|----------|--------------|
| GET | `/api/profile/me` | Any authenticated |
| GET | `/api/doctor/dashboard` | DOCTOR |
| GET | `/api/admin/users` | ADMIN |
| PUT | `/api/admin/users/{id}/role` | ADMIN |
| GET | `/api/public/health` | Public |

## Getting a Token (Postman)
```
POST http://localhost:8080/realms/demo-realm/protocol/openid-connect/token
Body (form-data):
  grant_type=password
  client_id=demo-client
  client_secret=your-secret
  username=testuser
  password=testpassword
```
