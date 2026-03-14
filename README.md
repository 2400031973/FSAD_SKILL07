# Skill 7 – REST API: CRUD Operations using ResponseEntity

## Project Overview
A Spring Boot REST API to manage university **Course** data with proper HTTP status codes and structured ResponseEntity responses.

---

## Project Structure

```
skill7/
├── pom.xml
├── README.md
└── src/main/
    ├── java/com/skill7/
    │   ├── Skill7Application.java          ← Entry point
    │   ├── entity/
    │   │   └── Course.java                 ← Task 1: Entity (courseId, title, duration, fee)
    │   ├── repository/
    │   │   └── CourseRepository.java       ← JPA Repository + search query
    │   ├── service/
    │   │   └── CourseService.java          ← Task 2: Full CRUD service layer
    │   └── controller/
    │       └── CourseController.java       ← Tasks 3 & 4: REST endpoints + ResponseEntity
    └── resources/
        └── application.properties          ← DB config
```

---

## Setup

1. **Create MySQL database:**
   ```sql
   CREATE DATABASE skill7_db;
   ```

2. **Update credentials** in `src/main/resources/application.properties`:
   ```
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

3. **Run the project:**
   ```bash
   mvn spring-boot:run
   ```
   Server starts at: `http://localhost:8080`

---

## API Endpoints

| Method | URL | Description | Success | Error |
|--------|-----|-------------|---------|-------|
| POST | `/courses` | Add new course | 201 CREATED | 400 BAD_REQUEST |
| GET | `/courses` | Get all courses | 200 OK | — |
| GET | `/courses/{id}` | Get course by ID | 200 OK | 404 NOT_FOUND |
| PUT | `/courses/{id}` | Update course | 200 OK | 404 NOT_FOUND |
| DELETE | `/courses/{id}` | Delete course | 200 OK | 404 NOT_FOUND |
| GET | `/courses/search/{title}` | Search by title | 200 OK | 404 NOT_FOUND |

---

## Task 6: Postman Testing Guide

### ✅ Valid Cases

**POST – Add course (201 CREATED)**
- Method: `POST`
- URL: `http://localhost:8080/courses`
- Body → raw → JSON:
```json
{
  "title": "Java Programming",
  "duration": 60,
  "fee": 4999.00
}
```

**GET – All courses (200 OK)**
- Method: `GET`
- URL: `http://localhost:8080/courses`

**GET – By ID (200 OK)**
- Method: `GET`
- URL: `http://localhost:8080/courses/1`

**PUT – Update course (200 OK)**
- Method: `PUT`
- URL: `http://localhost:8080/courses/1`
- Body → raw → JSON:
```json
{
  "title": "Advanced Java",
  "duration": 80,
  "fee": 6999.00
}
```

**DELETE – Delete course (200 OK)**
- Method: `DELETE`
- URL: `http://localhost:8080/courses/1`

**GET – Search by title (200 OK)**
- Method: `GET`
- URL: `http://localhost:8080/courses/search/Java`

---

### ❌ Invalid Cases

**POST – Missing title (400 BAD_REQUEST)**
```json
{ "duration": 40, "fee": 999 }
```

**GET – Non-existent ID (404 NOT_FOUND)**
- URL: `http://localhost:8080/courses/999`

**DELETE – Non-existent ID (404 NOT_FOUND)**
- URL: `http://localhost:8080/courses/999`

**Search – No match (404 NOT_FOUND)**
- URL: `http://localhost:8080/courses/search/xyz`

---

## Task 7: Push to GitHub

```bash
# Inside the skill7 folder
git init
git add .
git commit -m "Skill 7 – REST API CRUD using ResponseEntity"
git remote add origin https://github.com/YOUR_USERNAME/spring-boot-skill7.git
git branch -M main
git push -u origin main
```
