# Personal Blog — v1.0 (MC62)

A simple **Personal Blog** built with Spring Boot.  

The application reads articles stored as files on disk and displays them ordered by publication date.
It provides secured admin endpoints to add, edit, and delete articles.   

This project is backend-focused. The frontend is intentionally minimal, as UI polish was not the goal.

This project runs on **Java 8+** and is part of a collection of small projects made for fun and learning.   
https://roadmap.sh/projects/personal-blog
---
## Features

### Authentication
* Login with **username and password**
* Continue as **Guest**

### Admin dashboard
-  **Add Article**
   - Title
   - Content
   - Publication date auto-generated
-  **Read Article**
    - View title, content and publication date
    - Navigate back to
       - Home Page
       - Admin dashboard
  - **Edit Article**
    - Update Title
    - Update Content
  - **Delete Article**
    - Confirmation required before deletion



### Home Page
- View list of articles ordered by date
- **Read Article**
  - View title, content and publication date
  - Return to homepage
- When authenticated as Admin
  - **Back to admin dashboard** option is available

---
## Tech Stack

- Java 17
- Spring Boot
- Spring MVC
- Thymeleaf
- JUnit 5
- MockMvc
- Maven
---
## How to Run

1. Clone the repository
2. Run the application:

```bash
mvn spring-boot:run   
```

3. Open your browser and go to:

http://localhost:8080/


---
## Tests

Run all tests with:

mvn test

### Included tests
- Repository unit tests (file-based storage)
- Service unit tests using Mockito (repository mocked)