# Spring Commerce Platform

A Spring Boot backend for managing users, shipping addresses, and a product catalog. The API supports bulk user creation, product search, and soft deletion of products.

## Stack

- Java 21 and Spring Boot
- Spring MVC, Spring Data JPA, Hibernate, and Lombok
- H2 for local development and Actuator for health checks
- Maven Wrapper for building and testing

## Run locally

Install JDK 21 and run the application from the repository root.

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS or Linux, use `./mvnw spring-boot:run`. The API listens on `http://localhost:8080` by default. Check `GET /actuator/health` after startup.

The local H2 database runs in memory, so restarting the app clears its data. The H2 console is available at `/h2-console`. Use `jdbc:h2:mem:testdb`, username `sa`, and a blank password. The H2 console and broad Actuator exposure are local development settings. Restrict them before deploying.

## API endpoints

| Method | Path | What it does |
| --- | --- | --- |
| GET | `/api/users` | List users |
| GET | `/api/users/{id}` | Find a user by ID |
| POST | `/api/users` | Create one user from a JSON object |
| POST | `/api/users/bulk` | Create users from a JSON array |
| PUT | `/api/users/{id}` | Update a user |
| DELETE | `/api/users/{id}` | Delete a user |
| GET | `/api/products` | List active products |
| GET | `/api/products/Search?keyword=helmet` | Search active, in-stock products by name |
| POST | `/api/products` | Create a product |
| PUT | `/api/products/{id}` | Update supplied product fields |
| DELETE | `/api/products/{id}` | Mark a product inactive |

For a quick test, send this JSON to `POST /api/products` with `Content-Type: application/json`.

```json
{
  "name": "Display Helmet",
  "description": "A collectible helmet with a metallic finish",
  "price": 129.99,
  "stockQuantity": 15,
  "category": "Collectibles",
  "imageUrl": "https://example.com/images/display-helmet.jpg",
  "active": true
}
```

Expect `201 Created` with the saved product. Then try the search URL above.

## Tests

```powershell
.\mvnw.cmd test
```

On macOS or Linux, use `./mvnw test`.

Known issue in this snapshot. The user PUT endpoint can overwrite omitted fields with `null`. The test that expects those fields to be preserved currently fails.

## Roadmap

- Split the backend into microservices.
- Add Kafka and RabbitMQ messaging.
- Add a persistent database and Docker deployment.
- Add authentication and authorization with Keycloak.
