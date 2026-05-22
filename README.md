# Rest APIs

Spring Boot REST API practice project for managing students.

## Features

- Create a student
- Get all students
- Update a student
- Soft delete a student
- Spring Data JPA repository layer
- MySQL database configuration

## API Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/student/create` | Create a new student |
| `GET` | `/student/getall` | Fetch all students |
| `PUT` | `/student/update/{id}` | Update an existing student |
| `DELETE` | `/student/delete/{id}` | Soft delete a student |

## Run Locally

Set your database values first:

```bash
export DB_URL="jdbc:mysql://localhost:3306/Practice"
export DB_USERNAME="your_mysql_username"
export DB_PASSWORD="your_mysql_password"
```

Then run:

```bash
./mvnw spring-boot:run
```

## Notes

The original local database password was not uploaded. Use environment variables for private credentials.
