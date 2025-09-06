# Multi-Database User Aggregation Service

A Spring Boot application that aggregates user data from multiple databases through a single REST API endpoint.

## Features

- **Multi-Database Support**: PostgreSQL, MySQL, and Oracle
- **Configurable Data Sources**: Declarative configuration for unlimited data sources
- **Field Mapping**: Flexible column mapping between different database schemas
- **Concurrent Processing**: Parallel data fetching from multiple sources
- **OpenAPI Documentation**: Swagger UI for API exploration
- **Docker Support**: Easy deployment with Docker Compose

## Quick Start

### Docker Compose (recommended)
```bash
cd TestTask
docker-compose up -d
```

- App: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs

### Local Run
```bash
cd TestTask
mvn spring-boot:run
```

## Configure Data Sources
Edit `src/main/resources/data-sources.yml`:
```yaml
data-sources:
  sources:
    - name: my-postgres-db
      strategy: postgres
      url: jdbc:postgresql://localhost:5432/mydb
      table: users
      user: myuser
      password: mypassword
      mapping:
        id: user_id
        username: login
        name: first_name
        surname: last_name
```

## API
- GET `/api/v1/users` — aggregated users

Response example:
```json
[
  {"id":"example-user-id-1","username":"user-1","name":"User","surname":"Userenko"},
  {"id":"example-user-id-2","username":"user-2","name":"Testuser","surname":"Testov"}
]
```

## Development
```bash
mvn clean package
```

## Notes
- For production, externalize credentials and consider connection pooling.
