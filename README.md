# Online Language Learning Platform — Review 2 (Final Submission)

## Team Members
- Kartikey Gaur (Team Leader)
- Anurag Yadav
- Mohammad Anas

## Overview
This is the **final submission (Review 2)** for the Online Language Learning Platform. It extends the Review 1 foundation with:
- Full CRUD for Users and Courses (forms + validation)
- Improved error handling and meaningful messages
- Data validation (client-side in forms + server-side in DAOs)
- Transaction-safe enrollments and thread-safety
- Better project documentation and scripts to set up dependencies

## How this addresses Review 2 requirements
- Core features implemented and integrated (Users, Courses, Lessons, Enrollments)
- Error handling improved via `DatabaseException` and user-friendly messages
- Client-side validation in GUI forms; server-side validation in DAO methods
- Event handling optimized using dialogs, tables, and background thread for loading
- Code quality: modular packages, comments, and consistent naming
- Documentation: updated README and helpful scripts

## Quick Start (Windows)
1. Ensure Java (17+) is installed: `java -version`
2. Open the project folder in File Explorer and ensure `sqlite-jdbc-3.36.0.3.jar` is in the root. If not, run `scripts\download_sqlite_jdbc.bat` (requires PowerShell & internet)
3. Open CMD in the project root (type `cmd` in the Explorer address bar)
4. Create bin folder: `mkdir bin`
5. Compile:
   ```cmd
   javac -cp ".;sqlite-jdbc-3.36.0.3.jar" -d bin src\model\*.java src\dao\*.java src\db\*.java src\threads\*.java src\gui\*.java src\main\Main.java
   ```
6. Run:
   ```cmd
   java -cp "bin;sqlite-jdbc-3.36.0.3.jar" main.Main
   ```

## Notes for reviewers
- The GUI provides full CRUD dialogs for Users and Courses with validation
- Enrollment operation uses transaction and is synchronized for thread safety
- Database auto-creation uses `database/database.sql` and seeds initial data

## Files added/changed
- `src/gui` — improved GUI, forms dialogs
- `src/dao` — added update/find methods, validation
- `database/database.sql` — idempotent seed statements
- `scripts/download_sqlite_jdbc.bat` — convenience script
- `.gitignore` — to ignore bin, .idea, logs, and generated DB file

## GitHub & Submission
- Commit and push this folder to your repository. See `.gitignore` before pushing.
- If you need, run `scripts/download_sqlite_jdbc.bat` to fetch the JDBC JAR automatically.

---
Good luck — this build is prepared to meet the Review 2 rubric (data validation, robustness, integration, documentation).
