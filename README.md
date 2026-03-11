# Hotel API

A Spring Boot REST API for managing hotel data with JPA and H2 in-memory database.

## Features

- CRUD operations for hotels (Create, Read, Update, Delete)
- Hotel status management (AVAILABLE, OCCUPIED, UNDER_MAINTENANCE, CLOSED, RESERVED)
- Input validation with proper error handling
- Global exception handling with detailed error responses
- H2 in-memory database for development

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Hibernate
- H2 Database
- Jakarta Validation

## Project Structure

```
src/main/java/com/hotel/
├── HotelApiApplication.java       # Main application class
├── controller/
│   └── HotelController.java      # REST API endpoints
├── entity/
│   ├── Hotel.java                 # Hotel entity
│   └── HotelStatus.java           # Hotel status enum
├── repository/
│   └── HotelRepository.java       # JPA repository
├── service/
│   └── HotelService.java          # Business logic
└── exception/
    └── GlobalExceptionHandler.java # Global error handling
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/hotels` | Create a new hotel |
| GET | `/api/hotels` | Get all hotels |
| GET | `/api/hotels/{id}` | Get hotel by ID |
| PUT | `/api/hotels/{id}` | Update hotel |
| DELETE | `/api/hotels/{id}` | Delete hotel |

## Request Example

### Create Hotel
```json
POST /api/hotels
{
  "hotelId": 1,
  "name": "Grand Hotel",
  "location": "New York",
  "description": "A luxury hotel in Manhattan",
  "status": "AVAILABLE",
  "rating": 4.5,
  "pricePerNight": 250.00,
  "availableRooms": 50,
  "contactNumber": "+1-555-1234",
  "email": "info@grandhotel.com"
}
```

### Response Example
```json
{
  "hotelId": 1,
  "name": "Grand Hotel",
  "location": "New York",
  "description": "A luxury hotel in Manhattan",
  "date": "2024-01-15",
  "status": "AVAILABLE",
  "rating": 4.5,
  "pricePerNight": 250.0,
  "availableRooms": 50,
  "contactNumber": "+1-555-1234",
  "email": "info@grandhotel.com"
}
```

### Error Response
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Hotel ID cannot be null"
}
```

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven

### Build and Run
```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### H2 Console
Access the H2 database console at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:hoteldb`
- Username: `sa`
- Password: (empty)

## Configuration

Database and application settings can be configured in `src/main/resources/application.properties`.

## Error Handling

The API uses a global exception handler that provides consistent error responses:
- `IllegalArgumentException` - Returns 400 Bad Request
- `MethodArgumentNotValidException` - Returns 400 with validation errors
- Generic exceptions - Returns 500 Internal Server Error
