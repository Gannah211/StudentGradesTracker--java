# StudentGradesTracker

A simple web application for tracking student names and grades, built with Java Servlets, JSP, and MySQL. Developed as a hands-on introduction to Java EE MVC architecture.

## Tech Stack

- **Java Servlets** — controller layer, handles HTTP GET and POST requests
- **JSP + JSTL** — view layer, renders dynamic HTML using Expression Language
- **JDBC** — connects to MySQL and executes raw SQL queries
- **MySQL** — stores student records
- **Maven** — dependency management and build tool
- **Apache Tomcat 7** — servlet container (via tomcat7-maven-plugin)

## Features

- Add a new student with a name and grade
- View all students in a table
- MVC architecture: Servlet (controller) → DAO (model) → JSP (view)
- POST → Redirect → GET pattern to prevent duplicate form submissions

## Project Structure

```
StudentGradesTracker/
├── src/main/
│   ├── java/
│   │   ├── controller/
│   │   │   └── StudentServlet.java
│   │   └── model/
│   │       ├── Student.java
│   │       ├── StudentDAO.java
│   │       └── DBConnection.java
│   └── webapp/
│       ├── WEB-INF/
│       │   └── web.xml
│       └── students.jsp
└── pom.xml
```

## Setup & Run

### Prerequisites
- Java 11+
- Maven
- MySQL (via XAMPP or standalone)

### Steps

1. Clone the repository
   ```bash
   git clone https://github.com/Gannah211/StudentGradesTracker.git
   cd StudentGradesTracker
   ```

2. Create the database in MySQL
   ```sql
   CREATE DATABASE grades_db;
   USE grades_db;
   CREATE TABLE students (
       id    INT AUTO_INCREMENT PRIMARY KEY,
       name  VARCHAR(100) NOT NULL,
       grade INT          NOT NULL
   );
   ```

3. Update your database credentials in `DBConnection.java`
   ```java
   private static final String URL      = "jdbc:mysql://localhost:3306/grades_db";
   private static final String USER     = "root";
   private static final String PASSWORD = ""; // your password here
   ```

4. Run the application
   ```bash
   mvn tomcat7:run
   ```

5. Open your browser at
   ```
   http://localhost:8080/grades/students
   ```

## What I Learned

- How the Servlet lifecycle works (`init`, `service`, `destroy`)
- The difference between `forward` and `sendRedirect`
- The four request scopes: page, request, session, application
- Writing raw JDBC queries with `PreparedStatement`
- Using JSTL `<c:forEach>` and EL `${...}` instead of scriptlets in JSP
- Structuring a Java web app using the MVC pattern
