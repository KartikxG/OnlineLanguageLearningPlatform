PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS Users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    full_name TEXT NOT NULL,
    email TEXT,
    role TEXT NOT NULL CHECK(role IN ('STUDENT','INSTRUCTOR')),
    extra TEXT
);

CREATE TABLE IF NOT EXISTS Courses (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    description TEXT,
    instructor_id INTEGER,
    FOREIGN KEY(instructor_id) REFERENCES Users(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS Lessons (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    course_id INTEGER NOT NULL,
    title TEXT NOT NULL,
    content TEXT,
    FOREIGN KEY(course_id) REFERENCES Courses(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS Enrollments (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    course_id INTEGER NOT NULL,
    student_id INTEGER NOT NULL,
    enrolled_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(course_id) REFERENCES Courses(id) ON DELETE CASCADE,
    FOREIGN KEY(student_id) REFERENCES Users(id) ON DELETE CASCADE
);

-- Seed data (only if not present)
INSERT INTO Users(username, full_name, email, role, extra) SELECT 'instructor1','Priya Instructor','priya@example.com','INSTRUCTOR','Spanish' WHERE NOT EXISTS(SELECT 1 FROM Users WHERE username='instructor1');
INSERT INTO Users(username, full_name, email, role, extra) SELECT 'student1','Rahul Student','rahul@example.com','STUDENT','Spanish' WHERE NOT EXISTS(SELECT 1 FROM Users WHERE username='student1');

INSERT INTO Courses(title, description, instructor_id) SELECT 'Beginner Spanish','Intro to Spanish', (SELECT id FROM Users WHERE username='instructor1') WHERE NOT EXISTS(SELECT 1 FROM Courses WHERE title='Beginner Spanish');

INSERT INTO Lessons(course_id, title, content) SELECT (SELECT id FROM Courses WHERE title='Beginner Spanish'), 'Lesson 1', 'Alphabet and basics' WHERE NOT EXISTS(SELECT 1 FROM Lessons WHERE title='Lesson 1' AND course_id=(SELECT id FROM Courses WHERE title='Beginner Spanish'));
