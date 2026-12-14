CREATE DATABASE acad_db;

USE acad_db;
CREATE TABLE courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100) NOT NULL,
    duration VARCHAR(50),
    fees DECIMAL(10,2)
);

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    age INT,
    course_id INT,
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO courses (course_name, duration, fees)
VALUES
('Java Programming', '6 Months', 15000),
('Python Programming', '4 Months', 12000),
('Web Development', '5 Months', 14000);

INSERT INTO students (full_name, email, age, course_id)
VALUES
('Amey Jadhav', 'amey@gmail.com', 20, 1),
('Nishant Batwal', 'nishant@gmail.com', 21, 2),
('Priya Joshi', 'priya@gmail.com', 19, 3),
('Omkar Jadhav', 'omkar@gmail.com', 22, 1),
('Akash Brahmane', 'akash@gmail.com', 20, 2),
('Parth Sawant', 'parth@gmail.com', 23, 3);

SELECT * FROM students;

SELECT s.student_id, s.full_name, s.email, c.course_name
FROM students s
JOIN courses c
ON s.course_id = c.course_id
WHERE c.course_name = 'Java Programming';

SELECT * FROM students
ORDER BY age ASC;

INSERT INTO students (full_name, email, age, course_id)
VALUES ('Rohan Mehta', 'amit@gmail.com', 21, 1);
