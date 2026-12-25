# Chuka University — Student Records Management System (SRMS)

A Java desktop application built with **Swing**, **NIO.2 file persistence**, and **MySQL/JDBC**, following a layered architecture (Model → DAO → Service → View) and managed with **Maven**.

## Features

- Manage **Students, Courses, Tutors, Enrollments, Examination Results, and Course Allocations**
- Full **CRUD** operations with search, auto-generated IDs, and table selection
- Business rules:
  - Minimum **10 courses per semester**
  - Academic progression (promotion to next semester/year)
  - Graduation clearance (year ≥ 4 + met passed course requirements)
  - Auto grade calculation (`A`, `B`, `C`, `D`, `F`)
- **Reports**:
  - Student Academic Transcript
  - Course Enrollment Report
  - Tutor Course Load Report
  - Graduation Eligibility Report
  - Students on Probation Report
  - **Export Report to TXT** via `JFileChooser`
- **Dual persistence** configurable via `config.properties`:
  - `FILE` mode (`data/*.txt`)
  - `DATABASE` mode (MySQL `chuka_university_db`)
- **Authentication & Authorization**:
  - Login screen
  - SHA-256 password hashing (`PasswordUtil`)
  - Roles: `ADMIN` (full access) and `STUDENT` (restricted to Reports, locked to own ID)
  - User Management tab for creating admin/student accounts
- **Logging** via `java.util.logging` to `logs/srms.log`
- **JUnit 5** unit tests for password hashing and grade calculation

## Project Structure
