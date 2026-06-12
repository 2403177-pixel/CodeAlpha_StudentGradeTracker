# 🎓 Student Grade Tracker

**CodeAlpha Java Programming Internship — Task 1**  
**Author:** Pranav Jayawant Kadam  
**Student ID:** CA/DF1/126634

---

## 📌 About
A desktop Java Swing GUI application to track, manage, and analyze student grades across multiple subjects.

## ✨ Features
- Add any number of students
- Add custom subjects (5 default subjects pre-loaded)
- Enter grades (0–100) per student per subject
- Auto-calculate **Average**, **Highest**, **Lowest** scores
- Letter grade assignment (A+, A, B, C, D, F)
- **Class Summary** panel with grade distribution & ranking
- **Search** student by name for individual report
- Remove students
- Color-coded grade column

## 🖥 How to Run

### Prerequisites
- Java 11 or higher installed
- VS Code with *Extension Pack for Java* (or any Java IDE)

### Steps
```bash
# Compile
javac -d out src/Student.java src/StudentGradeTracker.java

# Run
java -cp out StudentGradeTracker
```

Or in VS Code: open `src/StudentGradeTracker.java` → click ▶ **Run**.

## 📂 Project Structure
```
CodeAlpha_StudentGradeTracker/
├── src/
│   ├── Student.java               # Student model
│   └── StudentGradeTracker.java   # Main Swing GUI
├── out/                           # Compiled classes (auto-generated)
└── README.md
```

## 🏫 Grade Scale
| Grade | Range  |
|-------|--------|
| A+    | 90–100 |
| A     | 80–89  |
| B     | 70–79  |
| C     | 60–69  |
| D     | 50–59  |
| F     | Below 50 |
