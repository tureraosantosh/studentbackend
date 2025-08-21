# Student CRUD API

A comprehensive RESTful API for managing student records built with Spring Boot, H2 database, and Swagger UI.

## Features

- **Complete CRUD Operations**: Create, Read, Update, Delete student records
- **Advanced Search**: Search students by name, gender, GPA range
- **Data Validation**: Comprehensive input validation with meaningful error messages
- **Swagger UI**: Interactive API documentation
- **H2 Database**: In-memory database with console access
- **Sample Data**: Pre-loaded sample student records for testing

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database**
- **Swagger UI (OpenAPI 3)**
- **Maven**

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd studentCrud
```

### 2. Build the Project
```bash
mvn clean install
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Base URL
```
http://localhost:8080/api/students
```

### Available Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| GET | `/api/students/email/{email}` | Get student by email |
| POST | `/api/students` | Create a new student |
| PUT | `/api/students/{id}` | Update an existing student |
| DELETE | `/api/students/{id}` | Delete a student |
| GET | `/api/students/search?name={name}` | Search students by name |
| GET | `/api/students/gender/{gender}` | Get students by gender |
| GET | `/api/students/gpa/greater-than?gpa={gpa}` | Get students with GPA > value |
| GET | `/api/students/gpa/between?minGpa={min}&maxGpa={max}` | Get students with GPA in range |
| GET | `/api/students/statistics` | Get student statistics |

## Swagger UI

Access the interactive API documentation at:
```
http://localhost:8080/swagger-ui.html
```

## H2 Database Console

Access the H2 database console at:
```
http://localhost:8080/h2-console
```

**Database Configuration:**
- JDBC URL: `jdbc:h2:mem:studentdb`
- Username: `sa`
- Password: `password`

## Sample Data

The application comes with 5 pre-loaded sample students:

1. **John Doe** - Male, GPA: 3.8
2. **Jane Smith** - Female, GPA: 3.9
3. **Michael Johnson** - Male, GPA: 3.5
4. **Sarah Williams** - Female, GPA: 3.7
5. **David Brown** - Male, GPA: 3.2

## API Examples

### Create a Student
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Alice",
    "lastName": "Johnson",
    "email": "alice.johnson@example.com",
    "dateOfBirth": "2001-06-15",
    "phoneNumber": "+1555123456",
    "address": "123 College Ave, University City, CA 92000",
    "gender": "FEMALE",
    "gpa": 3.6
  }'
```

### Get All Students
```bash
curl -X GET http://localhost:8080/api/students
```

### Search Students by Name
```bash
curl -X GET "http://localhost:8080/api/students/search?name=John"
```

### Get Students by Gender
```bash
curl -X GET http://localhost:8080/api/students/gender/MALE
```

### Get Students with High GPA
```bash
curl -X GET "http://localhost:8080/api/students/gpa/greater-than?gpa=3.5"
```

## Data Model

### Student Entity
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "dateOfBirth": "2000-01-15",
  "phoneNumber": "+1234567890",
  "address": "123 Main St, New York, NY 10001",
  "gender": "MALE",
  "gpa": 3.8
}
```

### Validation Rules
- **firstName**: Required, 2-50 characters
- **lastName**: Required, 2-50 characters
- **email**: Required, valid email format, unique
- **dateOfBirth**: Required, must be in the past
- **phoneNumber**: Required, valid phone number format
- **address**: Optional, max 200 characters
- **gender**: Optional (MALE, FEMALE, OTHER)
- **gpa**: Optional, 0.0-4.0 range

## Error Handling

The API returns appropriate HTTP status codes:
- `200` - Success
- `201` - Created
- `204` - No Content (for delete operations)
- `400` - Bad Request (validation errors)
- `404` - Not Found
- `409` - Conflict (duplicate email)

## Development

### Project Structure
```
src/main/java/com/example/studentcrud/
├── StudentCrudApplication.java
├── config/
│   └── DataLoader.java
├── controller/
│   └── StudentController.java
├── dto/
│   └── StudentDto.java
├── model/
│   ├── Student.java
│   └── Gender.java
├── repository/
│   └── StudentRepository.java
└── service/
    └── StudentService.java
```

### Running Tests
```bash
mvn test
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License. "# studentbackend" 
