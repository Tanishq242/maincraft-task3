# Contact Management Dashboard
### Maincrafts Technology – Java Full Stack Internship – Task 3

---

## Project Structure

```
contact-management/
├── backend/                          ← Spring Boot project
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/maincrafts/contactmanagement/
│       │   ├── ContactManagementApplication.java   ← Entry point
│       │   ├── controller/ContactController.java   ← REST endpoints
│       │   ├── model/Contact.java                  ← JPA Entity
│       │   └── repository/ContactRepository.java   ← DB access
│       └── resources/
│           └── application.properties              ← DB config
│
└── frontend/                         ← Plain HTML + JS
    ├── index.html                    ← Contact submission form
    └── contacts.html                 ← Admin dashboard (Task 3)
```

---

## Setup Instructions

### 1. MySQL – Create the Database

Open MySQL Workbench (or the MySQL CLI) and run:

```sql
CREATE DATABASE contact_db;
```

The `contacts` table is created **automatically** by Hibernate when you first start Spring Boot.

---

### 2. Backend – Configure & Run

**Step 1:** Open `backend/src/main/resources/application.properties`
and update your MySQL credentials:

```properties
spring.datasource.username=root
spring.datasource.password=your_password_here
```

**Step 2:** Open the `backend/` folder in IntelliJ IDEA.

**Step 3:** Run the application:
- Click the green ▶ Run button on `ContactManagementApplication.java`, OR
- From the terminal: `mvn spring-boot:run`

Spring Boot starts on **http://localhost:8080**

---

### 3. Frontend – Open in Browser

Just open the HTML files directly in your browser:

| File | Purpose |
|------|---------|
| `frontend/index.html` | Submit a new contact |
| `frontend/contacts.html` | Admin dashboard – view all contacts |

> No web server needed for the frontend. Open with `File → Open` in Chrome/Edge.

---

## REST API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| `POST` | `/api/contacts` | Save a new contact (from the form) |
| `GET`  | `/api/contacts` | Return all contacts as JSON ← **Task 3** |
| `DELETE` | `/api/contacts/{id}` | Delete a contact by ID |

### Example – GET /api/contacts response:
```json
[
  { "id": 1, "name": "Ravi Sharma",  "email": "ravi@example.com",  "message": "Hello!" },
  { "id": 2, "name": "Priya Verma", "email": "priya@example.com", "message": "Inquiry" }
]
```

---

## Key Concepts Covered (Task 3)

| Concept | Where |
|---------|-------|
| `@GetMapping("/contacts")` | `ContactController.java` – new Task 3 endpoint |
| `repo.findAll()` | Returns all rows from the `contacts` MySQL table |
| `@CrossOrigin` | Lets the HTML frontend call the Spring Boot API |
| `fetch()` API | `contacts.html` – fetches JSON and builds the table |
| Live search filter | Client-side filtering without extra API calls |
| Delete via `fetch()` | Calls `DELETE /api/contacts/{id}` from the browser |
