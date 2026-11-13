DROP TABLE IF EXISTS Student;
DROP TABLE IF EXISTS Teacher;

CREATE TABLE Teacher (
    id INT PRIMARY KEY,
    fullname VARCHAR(100),
    subject VARCHAR(50)
);

CREATE TABLE Student (
    id INT PRIMARY KEY,
    fullname VARCHAR(100),
    age INT,
    teacher_id INT,
    FOREIGN KEY (teacher_id) REFERENCES Teacher(id) 
);

INSERT INTO Teacher VALUES
(1, 'Aysel Məmmədova', 'Riyaziyyat'),
(2, 'Elçin Həsənov', 'Fizika'),
(3, 'Nigar Quliyeva', 'Kimya'),
(4, 'Rauf Əliyev', 'Tarix');

INSERT INTO Student VALUES
(1, 'Ali Vəliyev', 15, 1),
(2, 'Leyla Əhmədova', 16, 1),
(3, 'Kamran Sadiqov', 15, 2),
(4, 'Sevinc Rzayeva', 17, 3),
(5, 'Tural Hüseynov', 16, 3),
(6, 'Nurlan Quliyev', 15, NULL),
(7, 'Gülnar Babayeva', 16, NULL),
(8, 'Orxan Əliyev', 17, NULL);

SELECT s.fullname AS student, t.fullname AS teacher
FROM Student s
INNER JOIN Teacher t ON s.teacher_id = t.id;

SELECT s.fullname AS student, t.fullname AS teacher
FROM Student s
LEFT JOIN Teacher t ON s.teacher_id = t.id;

SELECT s.fullname AS student, t.fullname AS teacher
FROM Student s
FULL JOIN Teacher t ON s.teacher_id = t.id;


SELECT s.fullname AS student, t.fullname AS teacher
FROM Student s LEFT JOIN Teacher t ON s.teacher_id = t.id
UNION
SELECT s.fullname, t.fullname
FROM Student s RIGHT JOIN Teacher t ON s.teacher_id = t.id;

SELECT t.id, t.fullname
FROM Teacher t
LEFT JOIN Student s ON s.teacher_id = t.id
WHERE s.id IS NULL;

SELECT * FROM Teacher t
WHERE NOT EXISTS (SELECT 1 FROM Student s WHERE s.teacher_id = t.id);