# File Management REST API

A simple REST API developed using Java and Spring Boot for managing files.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Lombok
- Maven
- Postman
- Git and GitHub

## Features

- Create a file
- Get all files
- Delete a file by ID
- Automatically generate IDs
- Store files using ArrayList

## Entity

**File**

- id: Long
- title: String
- content: String

## API Endpoints

Base URL: `http://localhost:8080`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/get` | Get all files |
| POST | `/post` | Add a new file |
| DELETE | `/{id}` | Delete a file by ID |

## Request Examples

### Create a File

POST `/post`

```json
{
  "title": "Java Notes",
  "content": "Spring Boot materials"
}
```

### Get All Files

GET `/get`

### Delete a File

DELETE `/{id}`

Example: `/0`

## Data Storage

Files are stored in an in-memory ArrayList. Data is lost when the application restarts.

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Run the Spring Boot application.
4. Test the endpoints using Postman.

## Author

Asiman Sediyeva

GitHub: https://github.com/Asiman13
