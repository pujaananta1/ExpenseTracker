Got it! Here’s a fully **updated and personalized `README.md`** version for your project, keeping the style and structure exactly like the one you shared, but making it yours so you can put it in your GitHub repo:

````markdown
# Expense Tracker
A small project to understand Spring Boot, Spring Data JPA, and Spring Security.  
Expense Tracker is a service that comes with a default set of categories. APIs are available to add/edit/delete categories and expenses. Swagger UI is integrated and can be used to refer to API documentation.

---

## To run the application
Run the application locally (Maven must be available):

```bash
# Build and run
mvn -DskipTests package
java -jar target/expense-tracker-0.0.1-SNAPSHOT.jar

# Or run directly from Maven (development):
mvn -DskipTests spring-boot:run
```

---

## Deploy to Render (recommended)

This project is prepared for deployment to Render as a web service using Java 21 and MySQL. Render will provide a PORT environment variable that the app uses (see `application.properties`).

1. Create a new Web Service in Render and connect your repository.
2. Set the environment to `Java` and configure the following Build / Start commands:

Build Command:
```
mvn -DskipTests package
```

Start Command:
```
java -jar target/expense-tracker-0.0.1-SNAPSHOT.jar
```

3. Add the database and required environment variables (or add a managed MySQL database in Render). Required env vars:

- SPRING_DATASOURCE_URL (example: jdbc:mysql://<HOST>:<PORT>/<DB>?useSSL=false&serverTimezone=UTC)
- SPRING_DATASOURCE_USERNAME
- SPRING_DATASOURCE_PASSWORD

Additionally, set the basic auth credentials for the service (used for simple/basic auth):

- APP_USER (defaults to `admin`)
- APP_PASSWORD (defaults to `admin`)

Render sets PORT automatically, which the app uses.

---

## To access OpenAPI / Swagger UI

Local base URL:

```
http://localhost:8080
```

Swagger UI (springdoc) is available at:

```
http://localhost:8080/swagger-ui.html
or
http://localhost:8080/swagger-ui/index.html
```

Use **basic authentication** to access the REST endpoints (default credentials available in the code/config if enabled). Replace with secure credentials in production.

---

## Available REST endpoints

Refer to Swagger documentation for detailed information on headers, parameters, and request bodies.

**Category APIs:**

1. Get all categories: `GET /api/v1/category`
2. Get category by ID: `GET /api/v1/category?id={categoryId}`
3. Get category by name: `GET /api/v1/category?name={categoryName}`
4. Add new category: `POST /api/v1/category`
5. Delete existing categories by names: `DELETE /api/v1/category`
6. Delete an existing category by ID: `DELETE /api/v1/category/{categoryId}`
7. Update an existing category: `PUT /api/v1/category/{oldCategoryName}`

**Expense APIs:**

8. Get all expenses: `GET /api/v1/expenses`
9. Get expense by ID: `GET /api/v1/expenses?id={expenseId}`
10. Get expense by name: `GET /api/v1/expenses?name={expenseName}`
11. Add new expense: `POST /api/v1/expenses`
12. Delete existing expense: `DELETE /api/v1/expenses/{expenseId}`
13. Update an existing expense: `PUT /api/v1/expenses/{oldExpenseId}`

---

## Docker builds

Run a full local end-to-end test (start MySQL locally, run the init script, start the app) — I can do this here if you want (I can set up a local MySQL server if you want me to, but you said you don't want Docker).To create images for x86 and ARM platforms:

```bash
docker login ghcr.io

docker buildx create --name mybuilder
docker buildx use mybuilder

docker buildx build --platform linux/amd64,linux/arm64 \
  -t ghcr.io/<your-username>/expense-tracker:alpine --push .
```

Replace `<your-username>` with your GitHub or container registry username.

---

## Dependency Tracking

This project is configured with **CycloneDX Maven plugin** to generate an SBOM file.
As part of CI/CD, this SBOM file can be uploaded to [Dependency-Track](https://dependencytrack.org/) hosted on OCI for risk assessment.

```

---

If you want, I can also **update this README to include MySQL instead of PostgreSQL** and Java 21 / Spring Boot 3 details so everything is fully aligned with your current setup.  

Do you want me to do that next?
```
