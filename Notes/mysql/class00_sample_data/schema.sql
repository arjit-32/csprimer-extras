-- Shared sample schema for the MySQL notes (MySQL 8). Re-run any time to reset.
--   mysql -u root -p < class00_sample_data/schema.sql
DROP DATABASE IF EXISTS notes_shop;
CREATE DATABASE notes_shop CHARACTER SET utf8mb4;
USE notes_shop;

CREATE TABLE users (
  id         INT AUTO_INCREMENT PRIMARY KEY,
  name       VARCHAR(50)  NOT NULL,
  email      VARCHAR(100) NOT NULL UNIQUE,
  country    VARCHAR(2)   NOT NULL,
  age        INT,
  is_active  BOOLEAN      NOT NULL DEFAULT TRUE,
  created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE products (
  id       INT AUTO_INCREMENT PRIMARY KEY,
  name     VARCHAR(50)   NOT NULL,
  category VARCHAR(20)   NOT NULL,
  price    DECIMAL(10,2) NOT NULL CHECK (price >= 0)
) ENGINE=InnoDB;

CREATE TABLE orders (
  id         INT AUTO_INCREMENT PRIMARY KEY,
  user_id    INT           NOT NULL,
  status     VARCHAR(10)   NOT NULL DEFAULT 'pending',
  total      DECIMAL(10,2) NOT NULL,
  created_at DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id)
) ENGINE=InnoDB;

CREATE TABLE order_items (
  id         INT AUTO_INCREMENT PRIMARY KEY,
  order_id   INT NOT NULL,
  product_id INT NOT NULL,
  qty        INT NOT NULL,
  unit_price DECIMAL(10,2) NOT NULL,
  FOREIGN KEY (order_id)   REFERENCES orders(id) ON DELETE CASCADE,
  FOREIGN KEY (product_id) REFERENCES products(id)
) ENGINE=InnoDB;

CREATE TABLE employees (
  id         INT AUTO_INCREMENT PRIMARY KEY,
  name       VARCHAR(50) NOT NULL,
  dept       VARCHAR(20) NOT NULL,
  salary     INT NOT NULL,
  manager_id INT NULL,
  FOREIGN KEY (manager_id) REFERENCES employees(id)
) ENGINE=InnoDB;

INSERT INTO users (id, name, email, country, age, is_active, created_at) VALUES
 (1,'Asha','asha@x.com','IN',28,TRUE ,'2025-01-10 09:00:00'),
 (2,'Ben' ,'ben@x.com' ,'US',35,TRUE ,'2025-02-05 10:30:00'),
 (3,'Chen','chen@x.com','CN',42,TRUE ,'2025-02-20 14:00:00'),
 (4,'Dina','dina@x.com','IN',23,FALSE,'2025-03-01 08:15:00'),
 (5,'Eli' ,'eli@x.com' ,'US',31,TRUE ,'2025-03-15 17:45:00');

INSERT INTO products (id, name, category, price) VALUES
 (1,'Keyboard','accessory', 50.00),
 (2,'Mouse'   ,'accessory', 20.00),
 (3,'Monitor' ,'display'  ,200.00),
 (4,'Cable'   ,'accessory',  5.00);

INSERT INTO orders (id, user_id, status, total, created_at) VALUES
 (1,1,'paid'     , 90.00,'2025-03-01 10:00:00'),
 (2,1,'shipped'  , 20.00,'2025-03-05 11:00:00'),
 (3,2,'paid'     ,200.00,'2025-03-06 12:00:00'),
 (4,3,'cancelled', 50.00,'2025-03-07 13:00:00'),
 (5,2,'paid'     , 40.00,'2025-03-09 14:00:00'),
 (6,4,'pending'  ,  5.00,'2025-03-10 15:00:00');

INSERT INTO order_items (order_id, product_id, qty, unit_price) VALUES
 (1,1,1,50.00),(1,2,2,20.00),(2,4,4,5.00),(3,3,1,200.00),
 (4,1,1,50.00),(5,2,2,20.00),(6,4,1,5.00);

-- Eli (user 5) has no orders on purpose: handy for LEFT JOIN / NOT EXISTS.
INSERT INTO employees (id, name, dept, salary, manager_id) VALUES
 (1,'Root','Exec' ,200,NULL),
 (2,'Ann' ,'Eng'  ,120,1),
 (3,'Bob' ,'Eng'  ,100,1),
 (4,'Cy'  ,'Eng'  ,100,2),
 (5,'Di'  ,'Sales', 90,3),
 (6,'Ed'  ,'Sales', 80,3);
