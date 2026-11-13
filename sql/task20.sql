
DROP TABLE IF EXISTS employees CASCADE;

CREATE TABLE employees (
    id          INT PRIMARY KEY,
    first_name  VARCHAR(50),
    last_name   VARCHAR(50),
    department  VARCHAR(50),
    position1   VARCHAR(50),
    salary      INT,
    hire_date   DATE,
    city        VARCHAR(50)
);


INSERT INTO employees (id, first_name, last_name, department, position1, salary, hire_date, city)
VALUES
(1,  'Ali',     'Valiyev',   'IT',        'Developer',  5500, '2023-03-15', 'Baku'),
(2,  'Laylo',   'Karimova',  'IT',        'Developer',    1200, '2022-07-01', 'Baku'),
(3,  'Jasur',   'Aliyev',    'IT',         'Developer',   1100, '2024-01-10', 'Baku'),
(4,  'Dilnoza', 'Rahimova',  'Finance',   'Accountant', 1300, '2021-11-20', 'Tashkent'),
(5,  'Bobur',   'Toshev',    'IT',        'Tester',     5000, '2023-09-05', 'Namangan'),
(6,  'Malika',  'Usmonova',  'Sales',     'Manager',    1400, '2020-05-18', 'Andijan'),
(7,  'Sardor',  'Nazarov',   'IT',        'DevOps',     5700, '2022-02-14', 'Tashkent'),
(8,  'Nodira',  'Abdullayeva','HR',       'Recruiter',   950, '2024-04-22', 'Fergana'),
(9,  'Timur',   'Yusupov',   'Sales',     'Sales Rep',  8050, '2023-12-01', 'Samarkand'),
(10, 'Zarina',  'Ismoilova', 'Marketing', 'SMM',        1150, '2021-08-30', 'Bukhara');
SELECT
    AVG(salary) AS avg_salary,    
   SUM(salary) AS total_salary,  
    COUNT(*)    AS total_people,  
    MAX(salary) AS max_salary,    
    MIN(salary) AS min_salary    
FROM employees;



SELECT department, position1,
       AVG(salary) AS avg_salary,
       COUNT(*)    AS total_people
FROM employees
--WHERE hire_date >= '2020-01-01'
WHERE city='Baku'
GROUP BY department, position1
HAVING COUNT(*) > 2;
--HAVING AVG(salary) > 3000
--AND SUM(salary) > 8000;




