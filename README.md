# Employee API — Spring Boot + MongoDB

A runnable CRUD REST API using Java 17, Spring Boot, Spring Web, and Spring Data MongoDB.

## Prerequisites

- JDK 17 or later
- Maven 3.6+ (or use the Maven wrapper if you add one)
- MongoDB running locally on port 27017

## Start MongoDB with Docker

```bash
docker run -d --name employee-mongo -p 27017:27017 mongo:8
```

If the container already exists, start it with:

```bash
docker start employee-mongo
```

## Run the application

From this project directory:

```bash
mvn clean spring-boot:run
```

The API starts at `http://localhost:8080`.

## Endpoints

| Method | URL | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | List employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Test with curl

### Create

```bash
curl -i -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{"name":"John","department":"IT","salary":75000}'
```

The response contains the generated MongoDB ID. Use that ID in the following requests.

### List all

```bash
curl http://localhost:8080/api/employees
```

### Get by ID

```bash
curl http://localhost:8080/api/employees/YOUR_EMPLOYEE_ID
```

### Update

```bash
curl -i -X PUT http://localhost:8080/api/employees/YOUR_EMPLOYEE_ID \
  -H "Content-Type: application/json" \
  -d '{"name":"John Smith","department":"Engineering","salary":90000}'
```

### Delete

```bash
curl -i -X DELETE http://localhost:8080/api/employees/YOUR_EMPLOYEE_ID
```

## Project layers

- `model/Employee.java` — MongoDB document model
- `repository/EmployeeRepository.java` — Spring Data MongoDB access
- `service/EmployeeService.java` — business logic
- `controller/EmployeeController.java` — REST endpoints
- `exception/` — not-found exception and HTTP 404 handling

MongoDB creates the `employee_db` database and `employees` collection when the first employee is saved.
