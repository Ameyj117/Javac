# Student registration web app

This Maven WAR targets Java 17 and a Jakarta Servlet 6.0 container such as Tomcat 10.1. It uses the existing MySQL `students` table with columns `student_id` (auto increment), `full_name`, `email`, `age`, and `course`.

## Database setup

Create `src/main/resources/db.properties` with the database connection settings:

```properties
db.url=jdbc:mysql://localhost:3306/your_database?serverTimezone=UTC
db.username=your_mysql_user
db.password=your_mysql_password
```

The configured database must already contain the `students` table. No schema creation is performed by the app.
Keep `db.properties` out of source control when it contains real credentials.

## Build and run

Run `mvn package`, then deploy `target/student-registration.war` to Tomcat 10.1. Open `/student-registration/` to register a student or `/student-registration/students` to view the list.

The registration servlet validates all fields, checks email syntax and enforces age 15–100, then delegates the parameterized insert to `StudentDAO`. Successful posts redirect to the list. Validation and database failures return to the form with a message; database details go to the servlet container log.
