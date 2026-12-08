# Student Marks Record Manager

Java Programming Project-Based Learning (PBL) — 2026–27  
II Year B.Tech – I Semester  
Vasireddy Venkatadri International Technological University (VVITU)

## Team members
- Juluri Rakshitha Sri Vishnavi — `2025DCSBT10421`\n- Kajja Venkata Pravalika — `2025DCSBT10425`\n- Kancharla Rishitha Angel — `2025DCSBT10445`\n- Karasala Manjula — `2025DCSBT10464`\n- Karishma Inaganti — `2025DCSBT10466`\n
## Project overview
A Java desktop application with a JavaFX interface for maintaining subject-wise student marks. It supports adding records, viewing them in a table, searching by student name, filtering by subject, deleting selected records, automatic grade calculation, class summary and CSV-based persistence.

## Features
- Add student marks with roll number, name, subject and marks.
- Display records in a JavaFX `TableView`.
- Search by student name and filter by subject.
- Delete the selected record.
- Calculate grades: A (80–100), B (60–79.99), C (40–59.99), Fail (below 40).
- Display average, highest mark and fail count.
- Validate required fields and marks in the range 0–100.
- Load/save records in `marks.csv`.

## Technology
- Java JDK 21
- JavaFX SDK 21.0.13.1 (`javafx.controls`)
- CSV file storage using Java File I/O
- Visual Studio Code / Windows 11 (as documented in the report)

## Project structure
```text
Student_Marks_Record_Manager_PBL/
├── Project_Report.docx
├── Project_Presentation.pptx
├── README.md
├── marks.csv
├── src/
│   ├── Student.java
│   └── MarksApp.java
└── screenshots/
    └── images extracted from the project report
```

## Setup and execution
1. Install JDK 21.
2. Download and extract JavaFX SDK 21.0.13.1.
3. Open a terminal in the `src` directory (or copy `marks.csv` into the working directory from which the app is launched).
4. Replace the JavaFX path below with the location on your computer.

### Windows — compile
```bash
javac --module-path "C:\\javafx-sdk-21.0.13.1\\lib" --add-modules javafx.controls Student.java MarksApp.java
```

### Windows — run
```bash
java --module-path "C:\\javafx-sdk-21.0.13.1\\lib" --add-modules javafx.controls MarksApp
```

`marks.csv` is read/written relative to the application's current working directory. Keep the CSV in that directory to load the sample records.

## Grade rules
| Marks | Grade |
|---|---|
| 80 and above | A |
| 60 to below 80 | B |
| 40 to below 60 | C |
| Below 40 | Fail |

## Notes
- The report describes the current implementation and its limitations.
- The sample CSV contains illustrative records; replace them with permitted demo data before presenting.
- JavaFX is a separate SDK and is not bundled with JDK 21.
