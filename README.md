
# Account Service (Spring Boot)

Simple Spring Boot REST API (CRUD) for Account entity using H2 in-memory database.

## How to run (STS / IntelliJ)
1. Import as existing Maven project.
2. Run `AccountServiceApplication` main class.
3. H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:db)

## APIs
- POST /api/accounts
- GET /api/accounts
- GET /api/accounts/{id}
- PUT /api/accounts/{id}
- DELETE /api/accounts/{id}

Unit tests use Mockito and are under `src/test/java`.
