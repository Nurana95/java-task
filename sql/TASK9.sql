DROP TABLE IF EXISTS employees CASCADE;
CREATE TABLE employees (
    id         INT PRIMARY KEY,
    name       VARCHAR(50),
    department VARCHAR(50),
    salary     INT,
    age        INT
);

INSERT INTO employees (id, name, department, salary, age) VALUES
(1, 'Ali',    'IT',    3000, 25),
(2, 'Leyla',  'IT',    4000, 30),
(3, 'Orxan',  'HR',    2000, 28),
(4, 'Aysel',  'HR',    2500, 35),
(5, 'Rauf',   'Sales', 1800, 22),
(6, 'Nigar',  'Sales', 2200, 27),
(7, 'Kamran', 'IT',    5000, 40);

SELECT
    AVG(salary) AS avg_salary,    
   SUM(salary) AS total_salary,  
    COUNT(*)    AS total_people,  
    MAX(salary) AS max_salary,    
    MIN(salary) AS min_salary    
FROM employees;

SELECT department, AVG(salary) AS avg_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 2100;

SELECT department, COUNT(*) AS cnt
FROM employees
GROUP BY department
HAVING MAX(salary) > 2400;



SELECT department, COUNT(*) AS cnt
FROM employees
WHERE salary > 2000
GROUP BY department;




SELECT department, AVG(salary) AS avg_salary
FROM employees
WHERE age > 24               
GROUP BY department           
HAVING AVG(salary) > 2500;



SELECT department
FROM employees
GROUP BY department
HAVING AVG(salary) > 2000;




