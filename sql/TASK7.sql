DROP TABLE IF EXISTS Employee CASCADE;

CREATE TABLE Employee (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    position VARCHAR(50),
    manager_id INT NULL,
    FOREIGN KEY (manager_id) REFERENCES Employee(id)
);

INSERT INTO Employee VALUES
(1, 'Murad', 'CEO', NULL),
(2, 'Aysel', 'CTO', 1),
(3, 'Elnur', 'Developer', 2),
(4, 'Səbinə', 'Designer', 2);
SELECT e.name AS employee, m.name AS manager
FROM Employee e
INNER JOIN Employee m ON e.manager_id = m.id;