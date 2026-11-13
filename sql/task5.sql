DROP TABLE IF EXISTS orders CASCADE;
DROP TABLE IF EXISTS customers CASCADE;

CREATE TABLE customers (
    id INT PRIMARY KEY,
    name VARCHAR(50)
);

CREATE TABLE orders (
    id INT PRIMARY KEY,
    product VARCHAR(50),
    customers_id INT,
    FOREIGN KEY (customers_id) REFERENCES customers(id) ON DELETE SET NULL
);

INSERT INTO customers VALUES
(1, 'Ali'),
(2, 'Leyla'),
(3, 'Orxan');

INSERT INTO orders (id,product, customers_id)
VALUES (1,'laptop', 1), (2,'smartphone', 2), (3,'Mouse', 1);

SELECT * FROM customers;
DELETE FROM customers WHERE id=1;
SELECT * FROM orders;