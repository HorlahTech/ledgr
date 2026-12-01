
## Tech Stack
* **Language:** Java 25
* **Framework:** Spring Boot 4.x (Spring Web, Spring Data JPA, Spring Modulith)
* **Database:** PostgreSQL 
* **Database Migration:** Flyway 
* **Build Tool:** Maven 
* **Containerization:** Docker & Docker Compose

---

## Prerequisites
Before running this project locally, ensure you have the following installed:
* [Java Development Kit (JDK) 25](https://adoptium.net) or higher
* [Maven](https://apache.org) (or use the included `./mvnw` wrapper)
* [Docker](https://docker.com) (optional, for running databases or containerized builds)

---

## Getting Started

1. **Clone the repository:**
   ```bash
   git clone [https://github.com](https://github.com/HorlahTech/ledgr)
   cd ledgr
   ```

2. **Build the project:**
   ```bash
   ./mvnw clean install
   ```

---

## Configuration
The application uses (`application.properties`) located in `src/main/resources/`. 



## Running the Application

### Using Maven Wrapper
```bash
./mvnw spring-boot:run
```

### Using a Specific Spring Profile
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Using Docker Compose
To spin up the application along with its required dependencies (e.g., PostgreSQL,):
```bash
docker compose -f  ./docker-compose.yaml up
```

The application will be accessible at `http://localhost:8082`.

---

## Running Tests
Execute unit and integration tests using Maven:
```bash
./mvnw test
```

## License
This project is licensed under the [MIT License](LICENSE).
