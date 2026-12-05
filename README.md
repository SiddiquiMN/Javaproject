# MIST Attendance System

A Java Swing desktop attendance management application backed by an embedded **H2 SQL database** (with automatic first-run migration from bundled `.xlsx` spreadsheets via Apache POI), plus an interactive browser preview hosted on GitHub Pages.

> **Live Interactive Web Demo:** [**Open MIST Attendance System Demo**](https://siddiquimn.github.io/Javaproject/)  
> *(Try every screen, mark attendance, import a meeting chat `.txt` file, inspect student reports, and export PDFs directly in your browser — no installation required.)*

---

## Demo Teacher Credentials

| Teacher Name | User ID | Password | Assigned Courses |
| :--- | :--- | :--- | :--- |
| **Rania Mahmud** | `mist2201` | `ra1234` | `JAVA` (`CSE-220`), `C`, `DBMS`, `OS` |
| **Muhaimin Munir** | `mist2202` | `mu1234` | `DS AlGO` (`CSE-215`), `Compiler`, `AI`, `DEPT` |
| **Sumaiya Mustafina** | `mist2203` | `su1234` | `OOP`, `JAVA` (`CSE-220`), `DiscreteMath` (`CSE-101`), `C` |

---

## Feature UI Gallery

### 1. Welcome Screen
Entry screen with MIST branding and one-click launch into teacher authentication.

![Welcome Screen](Attendance_System-main/screenshots/01-welcome.png)

### 2. Teacher Login
Authenticates faculty against the `teachers` table in the embedded H2 SQL database (supports pressing `Enter` or clicking **Sign In**).

![Login Screen](Attendance_System-main/screenshots/02-login.png)

### 3. Department, Course & Date Selection
Loads the signed-in teacher's name and assigned courses dynamically alongside a `JDateChooser` calendar picker, leading to either **Attendance** or **Student Review**.

![Course Selection Screen](Attendance_System-main/screenshots/03-course-selection.png)

### 4. Interactive Attendance Sheet & Chat Import
Displays enrolled students with checkboxes, automatically restores saved records if attendance was already taken on the selected date, and supports **Attach File** to parse student IDs from Zoom/Google Meet saved chat `.txt` logs.

![Attendance Sheet Screen](Attendance_System-main/screenshots/04-attendance-sheet.png)

### 5. Daily Summary & Attendance History
Commits attendance and summary totals in a single SQL transaction, showing today's Present/Absent counts alongside the course's historical attendance summary table.

![Daily Summary Screen](Attendance_System-main/screenshots/05-daily-summary.png)

### 6. Individual Student Report
Queries total classes, present/absent counts, percentage, and collegiate eligibility (`Collegiate` > 75%, `Non-Collegiate` 60%–75%, `Dis-Collegiate` < 60%) for any enrolled student roll across all courses.

![Student Report Screen](Attendance_System-main/screenshots/06-student-report.png)

### 7. Overall Course Report & PDF Export
Filters the full class roster by `Collegiate`, `Non Collegiate`, or `Dis Collegiate` status and exports/prints the filtered table as a PDF.

![Overall Report Screen](Attendance_System-main/screenshots/07-overall-report.png)

---

## Quick Start (Desktop App)

### Prerequisites
- **Java 8 or higher** (JDK or JRE)

### Run Immediately (Pre-built JAR included)
- **Windows:** Double-click or run:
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
- **Or run the packaged JAR directly:**
  ```bash
  java -jar Attendance_System-main/dist/JavaApplication2.jar
  ```

### Rebuild from Source
```bat
cd Attendance_System-main
build.bat
```

---

## Tech Stack & Database Architecture

- **Frontend:** Java Swing (`javax.swing`, `JDateChooser` via `jcalendar-1.4.jar`, Nimbus Look & Feel)
- **Database:** Embedded **H2 SQL Database** (`h2-2.2.224.jar`, zero external server setup) stored in `Attendance_System-main/data/attendance_db`
  - **Tables:** `teachers`, `courses`, `teacher_courses`, `students`, `enrollments`, `attendance_records`, `attendance_summary`
  - **Auto-Seeding:** On first launch, `DatabaseManager` creates the schema and migrates all records from the bundled `.xlsx` files via **Apache POI 4.1.2** (with built-in fallback seed data if `.xlsx` files are moved).
- **Web Preview:** Static HTML/CSS/JS interactive app in [`docs/`](docs/) ready for **GitHub Pages**.

---

## Repository Structure

```text
Javaproject/
├── README.md
├── docs/                           # GitHub Pages live interactive web demo
│   ├── index.html
│   ├── styles.css
│   ├── app.js
│   ├── data.js
│   └── assets/
└── Attendance_System-main/         # Java Swing desktop application
    ├── src/javaapplication2/       # Java source, Swing forms & UI assets
    ├── lib/                        # Local relative JAR dependencies (H2, POI, JCalendar)
    ├── dist/                       # Runnable JavaApplication2.jar + dist/lib/
    ├── screenshots/                # Captured UI screenshots used in README
    ├── build.bat / run.bat / run.sh
    └── *.xlsx                      # Initial dataset migrated into H2 on first launch
```

---

## Enabling GitHub Pages (One-Time Repo Setting)

1. Open **Settings → Pages** in `SiddiquiMN/Javaproject`.
2. Under **Build and deployment → Source**, choose **Deploy from a branch**.
3. Select branch **`main`** and folder **`/docs`**, then click **Save**.
4. Your interactive demo will be live at `https://siddiquimn.github.io/Javaproject/`.
