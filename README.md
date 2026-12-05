# MIST Attendance System

A Java Swing desktop attendance management application backed by an embedded SQL database, with an interactive web preview.

> **Live Web Demo:** [**Open MIST Attendance System**](https://siddiquimn.github.io/Javaproject/)

---

## Login Credentials

| User ID | Password | Courses |
| :--- | :--- | :--- |
| `mist2201` | `ra1234` | `JAVA`, `C`, `DBMS`, `OS` |
| `mist2202` | `mu1234` | `DS AlGO`, `Compiler`, `AI`, `DEPT` |
| `mist2203` | `su1234` | `OOP`, `JAVA`, `DiscreteMath`, `C` |

---

## Feature UI Preview

### 1. Welcome Screen
Entry screen with application launch button.

![Welcome Screen](Attendance_System-main/screenshots/01-welcome.png)

### 2. Teacher Login
Faculty authentication screen.

![Login Screen](Attendance_System-main/screenshots/02-login.png)

### 3. Department, Course & Date Selection
Select department, assigned course, and date to record attendance or inspect reports.

![Course Selection Screen](Attendance_System-main/screenshots/03-course-selection.png)

### 4. Interactive Attendance Sheet & Chat Import
Mark student attendance directly or import roll numbers from a saved meeting chat `.txt` file.

![Attendance Sheet Screen](Attendance_System-main/screenshots/04-attendance-sheet.png)

### 5. Daily Summary & Attendance History
Displays present/absent counts for the saved session alongside previous session summaries.

![Daily Summary Screen](Attendance_System-main/screenshots/05-daily-summary.png)

### 6. Individual Student Report
View total classes, present/absent counts, attendance percentage, and collegiate status for a student roll.

![Student Report Screen](Attendance_System-main/screenshots/06-student-report.png)

### 7. Overall Course Report & PDF Export
Filter students by `Collegiate`, `Non Collegiate`, or `Dis Collegiate` status and export/print as PDF.

![Overall Report Screen](Attendance_System-main/screenshots/07-overall-report.png)

---

## How to Run

### Prerequisites
- **Java 8 or higher** (JDK or JRE)

### Run the Application
- **Windows:**
  ```bat
  cd Attendance_System-main
  run.bat
  ```
- **macOS / Linux:**
  ```bash
  cd Attendance_System-main
  chmod +x run.sh
  ./run.sh
  ```
- **Or run the JAR directly:**
  ```bash
  java -jar Attendance_System-main/dist/JavaApplication2.jar
  ```

### Build from Source
```bat
cd Attendance_System-main
build.bat
```
