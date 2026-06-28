# Student Management System Backend

A REST API built with **Kotlin + Ktor** for managing student records with JWT authentication.

## Features

- ✅ **Student Management** - Create, read, and delete student records
- 🔐 **JWT Authentication** - Secure endpoints with token-based auth
- 🗄️ **MySQL Database** - Persistent data storage with Exposed ORM
- 📋 **Input Validation** - Grade validation (0-100) and required fields
- 🚀 **Production Ready** - Environment-based configuration

## Tech Stack

- **Language**: Kotlin (JVM 21)
- **Framework**: Ktor 2.3.11
- **Database**: MySQL 8.3.0 + Exposed ORM
- **Authentication**: JWT (Auth0 library)
- **Serialization**: kotlinx-serialization

## API Endpoints

### Authentication
- `POST /login` - Get JWT token
  ```json
  {
    "username": "admin",
    "password": "password123"
  }
  ```

### Students (Public)
- `GET /students` - List all students

### Students (Protected - requires valid JWT)
- `POST /students` - Create new student
  ```json
  {
    "name": "John Doe",
    "grade": 85.5
  }
  ```
- `DELETE /students/{id}` - Delete a student

## Setup

### Prerequisites
- Java 21+
- MySQL 8.0+
- Gradle 8.0+

### Environment Variables

Set these in your IntelliJ Run Configuration:

```
DB_URL=jdbc:mysql://localhost:3306/kotlin_practice
DB_USER=root
DB_PASSWORD=your_password
JWT_SECRET=your-super-secret-key-change-this-in-production
```

Or create a `.env` file (add to `.gitignore`):
```
DB_URL=jdbc:mysql://localhost:3306/kotlin_practice
DB_USER=root
DB_PASSWORD=your_password
JWT_SECRET=your-super-secret-key-change-this-in-production
```

### Running the Server

1. Clone the repository
2. Set environment variables
3. Run: `./gradlew run` (or use IntelliJ's Run button)

The server starts on `http://localhost:8080`

## Testing

### Login
```bash
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password123"}'
```

### Get Students
```bash
curl http://localhost:8080/students
```

### Create Student (requires token)
```bash
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{"name":"Jane Smith","grade":92.5}'
```

## Project Structure

```
src/main/kotlin/
├── Main.kt           # Server entry point & JWT setup
├── Database.kt       # DB connection & schema
├── Models.kt         # Data classes
├── Auth.kt           # JWT token generation & user validation
├── Routes.kt         # Student CRUD endpoints
└── AuthRoutes.kt     # Login endpoint
```

## Security Notes

- ⚠️ Change the default `JWT_SECRET` in production
- ⚠️ Store credentials in environment variables, NOT in code
- ⚠️ Use `.env` or secure vaults for local development
- ⚠️ Implement proper user authentication (DB-backed instead of hardcoded)

## Future Improvements

- [ ] Store users in database instead of hardcoding
- [ ] Add password hashing (bcrypt)
- [ ] Add update student endpoint
- [ ] Add role-based access control (RBAC)
- [ ] Add comprehensive error handling
- [ ] Add logging system
- [ ] Add unit tests
- [ ] Add API documentation (Swagger)

## License

MIT
