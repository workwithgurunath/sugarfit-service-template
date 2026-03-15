 
## 1. How to Run
* **Pre-requisites**: Java 17, Maven, MySQL.
* **Database**: Create a schema named `sugarfit_db`.
* **Run**: Execute `mvn spring-boot:run` in the terminal.
* **Endpoints**:
    * `GET /health` - Returns application & DB status.
    * `POST /example` - Process data.
 
## 2. Design Decisions
* **Layered Architecture**: Used Controller-Service-DTO separation for clean code and maintainability.
* **Spring Boot Actuator**: Used for `/health` to provide real-world "operational readiness" (checks if DB is actually connected) instead of a hardcoded string.
* **Validation**: Integrated Jakarta Validation to ensure data integrity for incoming requests.
 
## 3. Assumptions
* Assumed `userId` is a required string.
* Assumed the service should run on port 8080 as a standard microservice.
 
## 4. Future Roadmap
* **Security**: Add JWT/OAuth2 authentication.
* **Infrastructure**: Add Dockerfile and CI/CD (GitHub Actions).
* **Documentation**: Integrate Swagger/OpenAPI for easier API discovery.
 