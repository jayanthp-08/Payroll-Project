# Payroll Management System (Spring Boot + Gradle + MySQL + Selenium)

This is a starter skeleton for a Payroll Management System using:
- Spring Boot (Java)
- Gradle
- MySQL (via Spring Data JPA / Hibernate)
- Selenium (for UI / system tests)
- Modules included: Employee, Salary & Payslip, Attendance, Authentication/Admin

## How to run

1. Install Java 17+ and Gradle (or use the Gradle wrapper if available).
2. Create a MySQL database and update `src/main/resources/application.properties` with your DB credentials.
3. Build and run:
   ```bash
   ./gradlew bootRun
   ```
   or
   ```bash
   gradle bootRun
   ```
4. The app runs at `http://localhost:8080`.

## Tests
- Unit and integration tests: `./gradlew test`
- Selenium tests are included under `src/test/java/...` and use WebDriverManager to download drivers automatically.
  Ensure the application is running before executing Selenium tests.

## Notes
- This is a minimal, well-organized starter. Expand controllers, services and repositories with real business logic as required.
- Replace placeholder values in `application.properties` before running.
