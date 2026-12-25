# Chuka University — Student Records Management System (SRMS)

A Java desktop application built with **Swing**, **NIO.2 file persistence**, and **MySQL/JDBC**, following a layered architecture (Model → DAO → Service → View).

## Features

- Manage **Students, Courses, Tutors, Enrollments, Examination Results, Course Allocations**
- Full **CRUD** with search and auto-generated IDs
- Business rules:
  - Minimum **10 courses per semester**
  - Academic progression (promotion to next year/semester)
  - Graduation clearance (year ≥ 4 + passed courses)
  - Auto grade calculation (A / B / C / D / F)
- **Reports**: Transcript, Course Enrollment, Tutor Load, Graduation Eligibility, On Probation
- **Dual persistence**: text files (`data/*.txt`) or MySQL (`chuka_university_db`)
- **Login system** with SHA-256 password hashing and role-based access (ADMIN / STUDENT)
- **JUnit 5** unit tests for password hashing and grade calculation

## Project Structure

```
chuka-srms/
├── config.properties        # mode=FILE|DATABASE + DB credentials
├── schema.sql               # MySQL schema + sample data
├── data/                    # text-file persistence
├── lib/                     # mysql-connector-j.jar, junit-platform-console-standalone.jar
├── src/com/chuka/srms/
│   ├── model/               # entities
│   ├── dao/                 # interfaces + file/ + db/ implementations
│   ├── service/             # business logic
│   ├── view/                # Swing GUI
│   └── util/                # FileUtil, DatabaseConnection, DAOFactory, Config, PasswordUtil, IdGenerator
└── test/com/chuka/srms/     # JUnit 5 tests
```

## How to Run

### Prerequisites
- JDK 17+
- MySQL Server (only if using DATABASE mode)
- `mysql-connector-j-8.0.33.jar` in `lib/`

### 1. Configure
Edit `config.properties`:
```properties
mode=DATABASE        # or FILE
db.url=jdbc:mysql://localhost:3306/chuka_university_db?useSSL=false&serverTimezone=UTC
db.user=root
db.password=YOUR_PASSWORD
```

### 2. Database setup (if mode=DATABASE)
```sql
source schema.sql
```

### 3. Compile
```powershell
javac -cp ".;lib/mysql-connector-j-8.0.33.jar" -d out src\com\chuka\srms\model\*.java src\com\chuka\srms\util\*.java src\com\chuka\srms\dao\*.java src\com\chuka\srms\dao\file\*.java src\com\chuka\srms\dao\db\*.java src\com\chuka\srms\service\*.java src\com\chuka\srms\view\*.java
```

### 4. Run
```powershell
java -cp "out;lib/mysql-connector-j-8.0.33.jar" com.chuka.srms.view.MainFrame
```

Default login: `admin` / `admin123`

## Running Tests
```powershell
javac -cp "out;lib/junit-platform-console-standalone-1.10.2.jar" -d out test\com\chuka\srms\util\PasswordUtilTest.java test\com\chuka\srms\service\ExaminationResultServiceTest.java
java -jar lib/junit-platform-console-standalone-1.10.2.jar --class-path out --scan-class-path
```

## Tech Stack
- Java 17+, Swing
- Java NIO.2 (`java.nio.file`)
- JDBC + MySQL 8
- JUnit 5
- Git / GitHub