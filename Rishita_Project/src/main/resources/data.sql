DROP TABLE IF EXISTS employees;
CREATE TABLE employees (
  id INT PRIMARY KEY,
  name VARCHAR(100),
  dept VARCHAR(100),
  salary DECIMAL(12,2)
);

INSERT INTO employees (id, name, dept, salary) VALUES (1,'Alice','Engineering',90000);
INSERT INTO employees (id, name, dept, salary) VALUES (2,'Bob','Engineering',120000);
INSERT INTO employees (id, name, dept, salary) VALUES (3,'Carol','HR',80000);
INSERT INTO employees (id, name, dept, salary) VALUES (4,'Dave','Sales',95000);
INSERT INTO employees (id, name, dept, salary) VALUES (5,'Eve','Sales',105000);
